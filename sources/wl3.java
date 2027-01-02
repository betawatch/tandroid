// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class wl3 extends z79 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final ave h;

    public wl3(int i, ave aveVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = aveVar;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return true;
    }

    @Override // d89
    public final int b() {
        return ut6.e0(this.d).m1.size();
    }

    @Override // d89
    public void t(z89 z89Var, int i) {
        jlb jlbVar;
        sh5 sh5Var = (sh5) z89Var.a;
        int i2 = this.d;
        z1d z1dVar = (z1d) ut6.e0(i2).m1.get(i);
        new yrb();
        ylc ylcVar = z1dVar.peer;
        long j = ylcVar.user_id;
        w8d w8dVar = null;
        if (j != 0) {
            w8dVar = rd7.w1(i2).b2(Long.valueOf(z1dVar.peer.user_id));
            jlbVar = null;
        } else {
            long j2 = ylcVar.channel_id;
            if (j2 != 0) {
                j = -j2;
                jlbVar = rd7.w1(i2).O0(Long.valueOf(z1dVar.peer.channel_id));
            } else {
                long j3 = ylcVar.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    jlbVar = rd7.w1(i2).O0(Long.valueOf(z1dVar.peer.chat_id));
                } else {
                    j = 0;
                    jlbVar = null;
                }
            }
        }
        sh5Var.setTag(Long.valueOf(j));
        sh5Var.a(j, true, w8dVar != null ? hif.k(w8dVar, true) : jlbVar != null ? jlbVar.monoforum ? dp4.i(i2, jlbVar, false) : jlbVar.title : "");
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        sh5 sh5Var = new sh5(this.h, this.c, this.e);
        if (this.f && !sh5Var.y) {
            sh5Var.y = true;
            jq7.f(sh5Var.h).h(sh5Var, jq7.o3, new ik3(sh5Var, (byte) 18));
        }
        sh5Var.setLayoutParams(new l89(pm.M(80.0f), pm.M(86.0f)));
        return new k79(sh5Var);
    }
}
