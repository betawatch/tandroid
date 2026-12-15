// default package

import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class zaf {
    public static rpb a(rpb rpbVar) {
        return !(rpbVar instanceof tpb) ? rpbVar instanceof spb ? rpbVar : rpbVar instanceof Serializable ? new spb(rpbVar) : new tpb(rpbVar) : rpbVar;
    }
}
