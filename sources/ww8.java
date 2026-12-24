// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ww8 implements c1d {
    public static final vzb a = eof.a(new f70((byte) 6));

    @Override // c1d
    public final e1d a(Context context, tq2 tq2Var, boolean z, pl2 pl2Var) {
        try {
            Class cls = (Class) a.get();
            Object newInstance = cls.getConstructor(null).newInstance(null);
            cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(newInstance, Boolean.FALSE);
            Object invoke = cls.getMethod("build", null).invoke(newInstance, null);
            invoke.getClass();
            return ((c1d) invoke).a(context, tq2Var, z, pl2Var);
        } catch (Exception e) {
            throw new v0d(e);
        }
    }
}
