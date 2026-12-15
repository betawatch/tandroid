// default package

import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class xaf {
    public static npb a(npb npbVar) {
        return !(npbVar instanceof ppb) ? npbVar instanceof opb ? npbVar : npbVar instanceof Serializable ? new opb(npbVar) : new ppb(npbVar) : npbVar;
    }
}
