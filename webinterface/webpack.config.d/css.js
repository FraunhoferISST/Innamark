/*
 * SPDX-FileCopyrightText: Copyright (c) 2026 Fraunhofer-Gesellschaft zur Förderung der angewandten Forschung e. V.
 * SPDX-License-Identifier: LicenseRef-Fraunhofer-Gesellschaft
 *
 * This work is licensed under the Fraunhofer License, based on the MIT License. See the LICENSE file for the full license text.
 */

config.module.rules.push({ test: /\.css$/, use: ["style-loader", { loader: "css-loader", options: {sourceMap: false} } ] });

