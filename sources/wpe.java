// default package

import java.io.IOException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wpe extends IOException {
    public wpe(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
