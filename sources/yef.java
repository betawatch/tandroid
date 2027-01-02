// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class yef {
    public final int a;

    public yef() {
        int i = zef.K;
        zef.K = i + 1;
        this.a = i;
    }

    public static void h(yef yefVar) {
        if (zef.M == null) {
            zef.M = new HashMap();
        }
        if (zef.L == null) {
            zef.L = new LongSparseArray();
        }
        Class<?> cls = yefVar.getClass();
        if (zef.M.containsKey(cls)) {
            return;
        }
        zef.M.put(cls, yefVar);
        zef.L.put(yefVar.a, yefVar);
    }

    public boolean c(zef zefVar, zef zefVar2) {
        return zefVar.K(zefVar2);
    }

    public View d(Context context, a89 a89Var, int i, ave aveVar) {
        p5 p5Var = new p5(i, aveVar, context);
        p5Var.setLayoutParams(f2i.c(-2.0f, -1));
        return p5Var;
    }

    public boolean e(zef zefVar, zef zefVar2) {
        return zefVar.L(zefVar2);
    }

    public boolean f() {
        return !(this instanceof rj9);
    }

    public boolean g() {
        return this instanceof n12;
    }

    public void a(a89 a89Var, View view, zef zefVar) {
    }

    public void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
    }
}
