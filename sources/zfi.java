// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class zfi {
    public static z0i a;

    public static synchronized hfi a(kei keiVar) {
        hfi hfiVar;
        synchronized (zfi.class) {
            z0i z0iVar = a;
            if (z0iVar == null) {
                z0iVar = new z0i((byte) 3);
                a = z0iVar;
            }
            hfiVar = (hfi) z0iVar.c(keiVar);
        }
        return hfiVar;
    }
}
