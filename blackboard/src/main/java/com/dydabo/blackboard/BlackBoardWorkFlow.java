/*
 * Copyright 2017 .
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.dydabo.blackboard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 *
 * @author viswadas leher <vleher@gmail.com>
 */
public class BlackBoardWorkFlow {

    private String name;
    private HashMap<Integer, List<BlackBoardAction>> flow = new HashMap<>();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void registerAction(BlackBoardAction action, Integer level) {
        // TODO: rename level to something more appropriate
        List<BlackBoardAction> actionList = flow.get(level);

        if (actionList == null) {
            actionList = new ArrayList<>();
        }

        actionList.add(action);
    }
}
