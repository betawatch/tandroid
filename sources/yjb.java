// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class yjb {
    public final int a;
    public final rl1 b;
    public final atb c;
    public final t69 d;
    public TL_account.TL_birthday e;
    public upb f;
    public upb[] g;
    public upb[] h;
    public boolean i;
    public upb j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final h51 m;

    public yjb(int i, rl1 rl1Var, atb atbVar) {
        this.a = i;
        this.b = rl1Var;
        this.c = atbVar;
        t69 t69Var = new t69(R.raw.cake, gl.M(66.0f), gl.M(66.0f), true, null);
        this.d = t69Var;
        t69Var.C(false);
        this.m = new h51(rl1Var);
    }

    public final void a(Canvas canvas) {
        int M = gl.M(66.0f);
        rl1 rl1Var = this.b;
        int width = (rl1Var.getWidth() - M) / 2;
        int M2 = gl.M(13.0f) + M;
        t69 t69Var = this.d;
        t69Var.setBounds(width, gl.M(13.0f), width + M, M2);
        t69Var.draw(canvas);
        this.f.c((rl1Var.getWidth() - this.f.j()) / 2.0f, gl.M(19.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + gl.M(19.0f) + M + gl.M(17.0f));
        int i = 0;
        for (int i2 = 0; i2 < this.g.length; i2++) {
            i = (int) (Math.max(this.g[i2].j(), this.h[i2].j()) + gl.M(9.0f) + gl.M(9.0f) + i);
        }
        int width2 = (rl1Var.getWidth() - i) / 2;
        int i3 = 0;
        while (i3 < this.g.length) {
            float max = Math.max(this.g[i3].j(), this.h[i3].j()) + gl.M(9.0f) + gl.M(9.0f);
            float f = width2;
            float f2 = (max / 2.0f) + f;
            int i4 = (int) (f + max);
            upb upbVar = this.g[i3];
            upbVar.c(f2 - (upbVar.j() / 2.0f), h, 0.75f, -1, canvas);
            upb upbVar2 = this.h[i3];
            upbVar2.c(f2 - (upbVar2.j() / 2.0f), gl.M(16.0f) + h, 1.0f, -1, canvas);
            i3++;
            width2 = i4;
        }
        if (this.i) {
            int M3 = gl.M(38.0f) + h;
            canvas.save();
            float j = this.j.j() + gl.M(26.0f);
            float M4 = gl.M(30.0f);
            float f3 = M3;
            RectF rectF = this.k;
            rectF.set((rl1Var.getWidth() - j) / 2.0f, f3, (rl1Var.getWidth() + j) / 2.0f, f3 + M4);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f4 = M4 / 2.0f;
            canvas.drawRoundRect(rectF, f4, f4, this.l);
            this.j.c(gl.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final void b() {
        ij.l(this.b.getContext(), ue6.M0(2131751629, null), ue6.M0(2131751628, null), this.e, new lm9(this, (byte) 19), null, true, false, this.c).W0();
    }

    public final void c(z77 z77Var) {
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) z77Var.k.action;
        this.e = tL_messageActionSuggestBirthday.birthday;
        upb upbVar = new upb(TextUtils.concat(z77Var.v, ":"), 13.0f, null);
        upbVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        upbVar.a();
        upbVar.o(gl.M(174.0f) - gl.M(32.0f));
        this.f = upbVar;
        int i = (tL_messageActionSuggestBirthday.birthday.flags & 1) != 0 ? 3 : 2;
        upb[] upbVarArr = new upb[i];
        this.g = upbVarArr;
        this.h = new upb[i];
        upbVarArr[0] = new upb(ue6.M0(2131751631, null), 11.0f, null);
        this.h[0] = new upb(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, gl.o());
        this.g[1] = new upb(ue6.M0(2131751630, null), 11.0f, null);
        upb[] upbVarArr2 = this.h;
        int i2 = tL_messageActionSuggestBirthday.birthday.month - 1;
        upbVarArr2[1] = new upb((i2 < 0 || i2 >= 12) ? String.valueOf(i2) : ue6.M0(new int[]{2131748832, 2131750786, 2131748429, 2131754158, 2131748408, 2131748810, 2131748812, 2131753880, 2131745283, 2131747547, 2131747552, 2131751562}[i2], null), 11.0f, gl.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            this.g[2] = new upb(ue6.M0(2131751626, null), 11.0f, null);
            this.h[2] = new upb(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, gl.o());
        }
        this.i = !z77Var.O3();
        atb atbVar = this.c;
        this.l.setColor(etb.p1(0.12f, atbVar != null ? atbVar.b() : etb.I.o() ? -1 : -16777216));
        this.j = new upb(ue6.M0(2131744038, null), 14.0f, gl.o());
    }
}
