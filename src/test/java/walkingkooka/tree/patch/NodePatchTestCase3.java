/*
 * Copyright 2019 Miroslav Pokorny (github.com/mP1)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package walkingkooka.tree.patch;

import org.junit.jupiter.api.Test;
import walkingkooka.Cast;
import walkingkooka.HashCodeEqualsDefinedTesting2;
import walkingkooka.reflect.PackagePrivateClassTesting;
import walkingkooka.reflect.TypeNameTesting;
import walkingkooka.tree.json.JsonNode;
import walkingkooka.tree.json.JsonPropertyName;
import walkingkooka.tree.json.marshall.JsonNodeMarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshallUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeMarshaller;
import walkingkooka.tree.json.marshall.JsonNodeMarshallerTesting2;
import walkingkooka.tree.json.marshall.JsonNodeMarshallerUnmarshallerTesting;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallContext;
import walkingkooka.tree.json.marshall.JsonNodeUnmarshallerTesting2;
import walkingkooka.tree.pointer.NodePointer;

import static org.junit.jupiter.api.Assertions.assertThrows;

public abstract class NodePatchTestCase3<P extends NodePatch<JsonNode, JsonPropertyName>> extends NodePatchTestCase2<P>
    implements HashCodeEqualsDefinedTesting2<P>,
    JsonNodeMarshallerTesting2<JsonNodeMarshaller<P, JsonNodeMarshallContext>, P, JsonNodeMarshallContext>,
    JsonNodeUnmarshallerTesting2<P>,
    JsonNodeMarshallerUnmarshallerTesting<P, JsonNodeMarshallUnmarshallContext>,
    PackagePrivateClassTesting<P>,
    TypeNameTesting<P> {

    NodePatchTestCase3() {
        super();
    }

    private final static NodePointer<JsonNode, JsonPropertyName> PATH = NodePointer.any(JsonNode.class);

    private final static JsonNode VALUE = JsonNode.nullNode();

    @Test
    public final void testApplyNullFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createPatch()
                .apply(null)
        );
    }

    @Test
    public final void testAddNullPathFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createPatch()
                .add(
                    null,
                    JsonNode.string("value")
                )
        );
    }

    @Test
    public final void testAddNullValueFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createPatch()
                .add(
                    PATH,
                    null
                )
        );
    }

    @Test
    public final void testCopyNullFromFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createPatch()
                .copy(
                    null,
                    PATH
                )
        );
    }

    @Test
    public final void testCopyNullPathFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createPatch()
                .copy(
                    PATH,
                    null
                )
        );
    }

    @Test
    public final void testCopyFromSameAsPathFails() {
        final NodePointer<JsonNode, JsonPropertyName> path = PATH;

        assertThrows(
            IllegalArgumentException.class,
            () -> this.createPatch()
                .copy(
                    path,
                    path
                )
        );
    }

    @Test
    public final void testMoveNullFromFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createPatch()
                .move(
                    null,
                    PATH
                )
        );
    }

    @Test
    public final void testMoveNullPathFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createPatch()
                .move(
                    PATH,
                    null
                )
        );
    }

    @Test
    public final void testMoveFromSameAsPathFails() {
        final NodePointer<JsonNode, JsonPropertyName> path = PATH;

        assertThrows(
            IllegalArgumentException.class,
            () -> this.createPatch()
                .move(
                    path,
                    path
                )
        );
    }

    @Test
    public final void testReplaceNullPathFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createPatch()
                .replace(
                    null,
                    VALUE
                )
        );
    }

    @Test
    public final void testReplaceNullValueFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createPatch()
                .replace(
                    PATH,
                    null
                )
        );
    }

    @Test
    public final void testRemoveNullFromFails() {
        assertThrows(
            NullPointerException.class,
            () -> this.createPatch()
                .remove(null)
        );
    }

    final void toJsonPatchAndCheck(final NodePatch<JsonNode, JsonPropertyName> patch,
                                   final String json) {
        this.toJsonPatchAndCheck(patch,
            JsonNode.parse(json));
    }

    final void toJsonPatchAndCheck(final NodePatch<JsonNode, JsonPropertyName> patch,
                                   final JsonNode node) {
        this.checkEquals(node,
            patch.toJsonPatch(),
            () -> patch + " toJsonPatch");
    }

  
    abstract P createPatch();

    @Override
    public final P createObject() {
        return this.createPatch();
    }
    
    // HasJsonNode......................................................................................................

    @Test
    public final void testUnmarshallBooleanNodeFails() {
        this.unmarshallFails(
            JsonNode.booleanNode(true)
        );
    }

    @Test
    public final void testUnmarshallNumberNodeFails() {
        this.unmarshallFails(
            JsonNode.number(123)
        );
    }

    @Test
    public final void testUnmarshallObjectNodeFails() {
        this.unmarshallFails(
            JsonNode.object()
        );
    }

    @Test
    public final void testUnmarshallStringNodeFails() {
        this.unmarshallFails(
            JsonNode.string("string123")
        );
    }

    @Override
    public JsonNodeMarshaller<P, JsonNodeMarshallContext> createJsonMarshaller() {
        return (final P nodePatch,
                final JsonNodeMarshallContext context) -> context.marshall(nodePatch);
    }
    
    @Override
    public final P unmarshall(final JsonNode from,
                              final JsonNodeUnmarshallContext context) {
        return Cast.to(
            NodePatch.unmarshall(
                from,
                context
            )
        );
    }

    @Override
    public final P createJsonNodeMarshallingValue() {
        return this.createPatch();
    }

    @Override
    public final Class<P> jsonNodeMarshallingValueType() {
        return this.type();
    }

    @Override
    public final JsonNodeMarshallUnmarshallContext createContext() {
        return JSON_NODE_MARSHALL_UNMARSHALL_CONTEXT;
    }

    // class............................................................................................................

    @Override
    public final String typeNamePrefix() {
        return NodePatch.class.getSimpleName();
    }
}
