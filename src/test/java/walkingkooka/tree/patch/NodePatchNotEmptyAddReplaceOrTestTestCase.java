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
import walkingkooka.tree.json.JsonNode;
import walkingkooka.tree.json.JsonPropertyName;
import walkingkooka.tree.pointer.NodePointer;

public abstract class NodePatchNotEmptyAddReplaceOrTestTestCase<P extends NodePatchNotEmptyAddReplaceOrTest<JsonNode, JsonPropertyName>> extends NodePatchNonEmptyTestCase<P> {

    NodePatchNotEmptyAddReplaceOrTestTestCase() {
        super();
    }

    @Test
    public final void testEqualsDifferentValue() {
        this.checkNotEquals(
            this.createPatch(
                PATH1,
                JsonNode.string("different")
            )
        );
    }

    @Test
    public final void testUnmarshallFromPropertyFails() {
        this.unmarshallFails2(
            "[{\"op\": \"$OP\", \"from\": \"/A1\", \"path\": \"/a1\", \"value-type\": \"json\", \"value\": \"value1\"}]"
        );
    }

    @Test
    public final void testUnmarshallPathNameTypeMissingFails() {
        this.unmarshallFails2(
            "[{\"op\": \"$OP\", \"path\": \"/a1\", \"value-type\": \"json\", \"value\": \"value1\"}]"
        );
    }

    @Test
    public final void testUnmarshallPathMissingFails() {
        this.unmarshallFails2(
            "[{\"op\": \"$OP\", \"path-name-type\": \"json-property-name\", \"value-type\": \"json\", \"value\": \"value1\"}]");
    }

    @Test
    public final void testUnmarshallPathInvalidFails() {
        this.unmarshallFails2("[{\"op\": \"$OP\", \"path-name-type\": \"json-property-name\", \"path\": \"!!!\", \"value-type\": \"json\", \"value\": \"value1\"}]");
    }

    @Test
    public final void testUnmarshallValueTypeMissingFails() {
        this.unmarshallFails2("[{\"op\": \"$OP\", \"path-name-type\": \"json-property-name\", \"path\": \"/a1\", \"value\": \"value1\"}]");
    }

    @Test
    public final void testUnmarshallValueMissingFails() {
        this.unmarshallFails2("[{\"op\": \"$OP\", \"path-name-type\": \"json-property-name\", \"path\": \"/a1\", \"value-type\": \"json\"}]");
    }

    @Test
    public final void testUnmarshall() {
        this.unmarshallAndCheck2("[{\n" +
                "  \"op\": \"$OP\",\n" +
                "  \"path-name-type\": \"json-property-name\",\n" +
                "  \"path\": \"/a1\",\n" +
                "  \"value-type\": \"json\",\n" +
                "  \"value\": \"value1\"\n" +
                "}]",
            this.createPatch());
    }

    @Test
    public final void testUnmarshall2() {
        this.unmarshallAndCheck2("[{\n" +
                "  \"op\": \"$OP\",\n" +
                "  \"path-name-type\": \"json-property-name\",\n" +
                "  \"path\": \"/b2\",\n" +
                "  \"value-type\": \"json\",\n" +
                "  \"value\": \"value2\"\n" +
                "}]",
            this.createPatch(PATH2, VALUE2));
    }

    @Test
    public final void testUnmarshall3() {
        this.unmarshallAndCheck2("[{\n" +
                "  \"op\": \"$OP\",\n" +
                "  \"path-name-type\": \"json-property-name\",\n" +
                "  \"path\": \"/b2\",\n" +
                "  \"value\": \"value2\",\n" +
                "  \"value-type\": \"json\"\n" +
                "}]",
            this.createPatch(PATH2, VALUE2));
    }

    @Test
    public final void testUnmarshallMissingPathNameType() {
        this.unmarshallAndCheck2("[{\n" +
                "  \"op\": \"$OP\",\n" +
                "  \"path-name-type\": \"json-property-name\",\n" +
                "  \"path\": \"/123\",\n" +
                "  \"value-type\": \"json\",\n" +
                "  \"value\": \"value1\"\n" +
                "}]",
            this.createPatch(NodePointer.indexed(123, JsonNode.class)));
    }

    @Test
    public final void testMarshall() {
        this.marshallAndCheck2(this.createPatch(),
            "[{\"op\": \"$OP\", \"path-name-type\": \"json-property-name\", \"path\": \"/a1\", \"value-type\": \"json\", \"value\": \"value1\"}]"
        );
    }

    @Test
    public final void testMarshall2() {
        this.marshallAndCheck2(
            this.createPatch(
                PATH2,
                VALUE2
            ),
            "[{\"op\": \"$OP\", \"path-name-type\": \"json-property-name\", \"path\": \"/b2\", \"value-type\": \"json\", \"value\": \"value2\"}]"
        );
    }

    @Test
    public final void testMarshallUnmarshall() {
        this.marshallWithTypeUnmarshallTwiceAndCheck(
            this.createPatch()
                .add(
                    PATH2,
                    VALUE2
                )
        );
    }

    @Test
    public final void testMarshallUnmarshall2() {
        this.marshallWithTypeUnmarshallTwiceAndCheck(
            this.createPatch()
                .add(
                    PATH2,
                    VALUE2
                ).add(
                    PATH3,
                    VALUE3
                )
        );
    }

    // fromJsonPatch/toJsonPatch..........................................................................................

    @Test
    public final void testFromJsonPatch() {
        this.fromJsonPatchAndCheck2(
            "[{\"op\": \"$OP\", \"path\": \"/a1\", \"value\": \"value1\"}]",
            this.createPatch()
        );
    }

    @Test
    public final void testToJsonPatch() {
        this.toJsonPatchAndCheck2(
            this.createPatch(),
            "[{\"op\": \"$OP\", \"path\": \"/a1\", \"value\": \"value1\"}]"
        );
    }

    @Override //
    final P createPatch(final NodePointer<JsonNode, JsonPropertyName> path) {
        return this.createPatch(
            path,
            VALUE1
        );
    }

    abstract P createPatch(final NodePointer<JsonNode, JsonPropertyName> path,
                           final JsonNode value);
}
