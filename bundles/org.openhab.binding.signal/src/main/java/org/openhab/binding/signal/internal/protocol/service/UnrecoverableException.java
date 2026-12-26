/*
 * Copyright (c) 2010-2026 Contributors to the openHAB project
 *
 * See the NOTICE file(s) distributed with this work for additional
 * information.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License 2.0 which is available at
 * http://www.eclipse.org/legal/epl-2.0
 *
 * SPDX-License-Identifier: EPL-2.0
 */

package org.openhab.binding.signal.internal.protocol.service;

import java.io.Serial;

/**
 * To notify fatal error
 *
 * @author Gwendal ROULLEAU - Initial contribution
 */
public class UnrecoverableException extends Exception {

    @Serial
    private static final long serialVersionUID = 1L;

    public UnrecoverableException(String message, Exception cause) {
        super(message, cause);
    }

    public UnrecoverableException(String message) {
        super(message);
    }
}
