// default package

import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class wmf {
    public static oyb a(oyb oybVar) {
        return !(oybVar instanceof qyb) ? oybVar instanceof pyb ? oybVar : oybVar instanceof Serializable ? new pyb(oybVar) : new qyb(oybVar) : oybVar;
    }
}
