// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vk9 extends ik9 {
    public final boolean A0;
    public final boolean B0;
    public final okc w0;
    public final dsb x0;
    public final qnc y0;
    public final znc z0;

    public vk9(al9 al9Var, Rect rect, int i, okc okcVar, boolean z) {
        super(al9Var, rect, i, z);
        int i2;
        int i3;
        int i4;
        this.w0 = okcVar;
        dsb s = al9Var.s(okcVar.video_id);
        this.x0 = s;
        boolean Y4 = n57.Y4(s);
        this.B0 = Y4;
        int i5 = 0;
        this.A0 = Y4 || n57.F3(s, false);
        int i6 = 100;
        if (s != null) {
            this.y0 = sc4.y(s.thumbs, jq7.q5, false, null, true);
            this.z0 = sc4.T(s.thumbs);
            while (true) {
                if (i5 >= this.x0.attributes.size()) {
                    i2 = 100;
                    i3 = 100;
                    break;
                }
                esb esbVar = this.x0.attributes.get(i5);
                if (esbVar instanceof psb) {
                    i3 = esbVar.w;
                    i2 = esbVar.h;
                    break;
                }
                i5++;
            }
            if (i3 <= 0 || i2 <= 0) {
                qnc qncVar = this.y0;
                if (qncVar != null) {
                    int i7 = qncVar.w;
                    i6 = qncVar.h;
                    i4 = i7;
                } else {
                    i4 = 100;
                }
                int i8 = i6;
                i6 = i4;
                i2 = i8;
            } else {
                i6 = i3;
            }
        } else {
            this.y0 = null;
            this.z0 = null;
            i2 = 100;
        }
        int i9 = this.c;
        int max = (int) ((i9 / Math.max(1, i6)) * i2);
        Point point = pm.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i9 = (int) ((max2 / Math.max(1, i2)) * i6);
            max = max2;
        }
        this.h0 = i9;
        this.i0 = max;
        n0();
    }

    @Override // ik9
    public final boolean j0() {
        if (this.B0) {
            boolean z = yda.a;
            return a3i.e(1024);
        }
        boolean z2 = yda.a;
        return a3i.e(2048);
    }

    @Override // ik9
    public final void k0(boolean z) {
        dsb dsbVar = this.x0;
        if (dsbVar == null) {
            return;
        }
        znc zncVar = this.z0;
        vo5 c = zncVar != null ? vo5.c(zncVar, dsbVar) : null;
        qnc qncVar = this.y0;
        vo5 c2 = qncVar != null ? vo5.c(qncVar, dsbVar) : null;
        vo5 b = vo5.b(dsbVar);
        ImageReceiver imageReceiver = this.d0;
        imageReceiver.R = b;
        al9 al9Var = this.a;
        if (!z || !this.A0 || (!j0() && !this.r0)) {
            imageReceiver.W(null, null, c2, null, c, "b1", null, dsbVar.size, "mp4", al9Var.b, 1);
            return;
        }
        imageReceiver.x0 = true;
        imageReceiver.L(1);
        imageReceiver.W(vo5.b(dsbVar), "g", c2, null, c, "b1", null, dsbVar.size, "mp4", al9Var.b, 1);
    }

    @Override // ik9
    public final boolean l0() {
        dsb dsbVar = this.x0;
        if (dsbVar == null) {
            return false;
        }
        if (this.A0) {
            return j0() && cr3.q(this.a.a).c(4, dsbVar.size);
        }
        return true;
    }

    @Override // ik9
    public final boolean m0() {
        dsb dsbVar = this.x0;
        if (dsbVar != null) {
            al9 al9Var = this.a;
            sc4.I(al9Var.a);
            File L = sc4.L(dsbVar);
            sc4.I(al9Var.a);
            File M = sc4.M(dsbVar, null, true, true);
            if ((L == null || !L.exists()) && (M == null || !M.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // ik9
    public final oic o0() {
        return this.w0;
    }

    @Override // ik9
    public final String p0() {
        return sc4.t(null, this.x0);
    }

    @Override // ik9
    public final boolean q0() {
        return this.A0;
    }

    @Override // ik9
    public final boolean r0() {
        return this.B0;
    }

    @Override // ik9
    public final boolean s0() {
        okc okcVar = this.w0;
        return okcVar != null && okcVar.spoiler;
    }
}
