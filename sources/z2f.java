// default package

import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class z2f {
    public static mib a(mib mibVar) {
        return !(mibVar instanceof oib) ? mibVar instanceof nib ? mibVar : mibVar instanceof Serializable ? new nib(mibVar) : new oib(mibVar) : mibVar;
    }
}
