// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vp2 extends wz0 {
    public tjc O1;
    public boolean P1;
    public final FrameLayout Q1;
    public final boolean R1;
    public final boolean S1;
    public int T1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vp2(Context context, TLRPC.Chat chat, long j, zmc zmcVar) {
        super((ayb) null, context, false);
        h49 h49Var;
        int i;
        int i2;
        h49 h49Var2;
        TLRPC.User X1 = mj7.s1(this.a).X1(Long.valueOf(j));
        TLRPC.Chat M0 = mj7.s1(this.a).M0(Long.valueOf(-j));
        this.S1 = tlc.v(X1);
        this.R1 = bf2.V(M0);
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        this.k1.setTitle(E0());
        p0(eyb.U6);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        frameLayout.setPadding(0, bm.M(3.0f), 0, bm.M(3.0f));
        frameLayout.setLayoutParams(new rg9(-1, -2));
        h49 h49Var3 = new h49(context, null);
        if (M0 != null) {
            h49Var = h49Var3;
            i = -1;
            h49Var.z(M0, null, M0.title, ii6.H(' ', "Members", M0.participants_count), false, false);
        } else {
            h49Var = h49Var3;
            i = -1;
            if (X1 != null) {
                i2 = -1;
                h49Var2 = h49Var;
                h49Var2.z(X1, null, si3.l(X1), ii6.M0(2131753143, null), false, false);
                frameLayout.addView(h49Var2, j3f.c(-2.0f, i2));
                eg9 eg9Var = this.j1;
                int i3 = this.s0;
                eg9Var.setPadding(i3, 0, i3, bm.M(64.0f) + bm.n);
                this.j1.y1();
                this.j1.setClipToPadding(false);
                this.j1.setOnItemClickListener(new u(this, (byte) 15));
                o61 o61Var = new o61(this.H0, context, true);
                if (chat == null) {
                    o61Var.setText(ii6.M0(bf2.w(27, chat) ? 2131751933 : 2131751930, null));
                } else {
                    o61Var.setText(ii6.M0(2131751898, null));
                }
                o61Var.f();
                o61Var.setOnClickListener(new c0(this, zmcVar, chat, (byte) 25));
                this.b.addView(o61Var, j3f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(12.0f) + bm.n));
                this.O1.O(false);
            }
        }
        i2 = i;
        h49Var2 = h49Var;
        frameLayout.addView(h49Var2, j3f.c(-2.0f, i2));
        eg9 eg9Var2 = this.j1;
        int i32 = this.s0;
        eg9Var2.setPadding(i32, 0, i32, bm.M(64.0f) + bm.n);
        this.j1.y1();
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new u(this, (byte) 15));
        o61 o61Var2 = new o61(this.H0, context, true);
        if (chat == null) {
        }
        o61Var2.f();
        o61Var2.setOnClickListener(new c0(this, zmcVar, chat, (byte) 25));
        this.b.addView(o61Var2, j3f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(12.0f) + bm.n));
        this.O1.O(false);
    }

    @Override // wz0
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(this.j1, getContext(), this.a, 0, false, new la2(this, (byte) 7), this.H0);
        this.O1 = tjcVar;
        tjcVar.r = false;
        return tjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return ii6.M0(this.S1 ? 2131751941 : 2131751936, null);
    }

    public final void T0(zmc zmcVar, boolean z, boolean z2) {
        if (z2 && !z && !this.S1) {
            dk.M(getContext(), this.H0, ii6.M0(2131751929, null), ii6.M0(this.R1 ? 2131751932 : 2131751931, null), ii6.M0(2131754479, null), new qg7((Object) this, (Object) zmcVar, z, (byte) 15)).show();
        } else {
            zmcVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            int i = this.T1 + 1;
            eg9 eg9Var = this.j1;
            View a1 = eg9Var.a1(i);
            if (a1 instanceof kb9) {
                ((kb9) a1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View a12 = eg9Var.a1(this.T1 + 2);
            if (a12 instanceof kb9) {
                ((kb9) a12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
