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

import walkingkooka.tree.json.JsonNode;
import walkingkooka.tree.json.JsonPropertyName;
import walkingkooka.tree.pointer.NodePointer;

import static org.junit.jupiter.api.Assertions.assertThrows;

public abstract class NodePatchTestCase2<P> extends NodePatchTestCase<P> {

    NodePatchTestCase2() {
        super();
    }

    final static JsonPropertyName PROPERTY1 = JsonPropertyName.with("a1");

    final static JsonNode VALUE1 = JsonNode.string("value1");

    final static NodePointer<JsonNode, JsonPropertyName> PATH1 = NodePointer.named(
        PROPERTY1,
        JsonNode.class
    );

    final static JsonPropertyName PROPERTY2 = JsonPropertyName.with("b2");

    final static JsonNode VALUE2 = JsonNode.string("value2");

    final static NodePointer<JsonNode, JsonPropertyName> PATH2 = NodePointer.named(
        PROPERTY2,
        JsonNode.class
    );

    final static JsonPropertyName PROPERTY3 = JsonPropertyName.with("c3");

    final static JsonNode VALUE3 = JsonNode.string("value3");

    final static NodePointer<JsonNode, JsonPropertyName> PATH3 = NodePointer.named(
        PROPERTY3,
        JsonNode.class
    );

    final static NodePointer<JsonNode, JsonPropertyName> pointer(final String path) {
        return NodePointer.parse(
            path,
            JsonPropertyName::with,
            JsonNode.class
        );
    }

    final void applyAndCheck(final NodePatch<JsonNode, JsonPropertyName> patch,
                             final String before,
                             final String expected) {
        this.applyAndCheck(patch,
            JsonNode.parse(before),
            JsonNode.parse(expected));
    }

    final void applyAndCheck(final NodePatch<JsonNode, JsonPropertyName> patch,
                             final JsonNode before,
                             final JsonNode expected) {
        this.checkEquals(expected,
            patch.apply(before),
            () -> "patch " + patch + " failed");
    }

    final ApplyNodePatchException applyFails(final NodePatch<JsonNode, JsonPropertyName> patch,
                                             final String json) {
        return this.applyFails(patch, JsonNode.parse(json));
    }

    final ApplyNodePatchException applyFails(final NodePatch<JsonNode, JsonPropertyName> patch,
                                             final JsonNode before) {
        return assertThrows(
            ApplyNodePatchException.class,
            () -> patch.apply(before)
        );
    }
}
