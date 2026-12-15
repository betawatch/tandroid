// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vp2 extends wz0 {
    public vjc O1;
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
    public vp2(Context context, TLRPC.Chat chat, long j, cnc cncVar) {
        super((cyb) null, context, false);
        k49 k49Var;
        int i;
        int i2;
        k49 k49Var2;
        TLRPC.User X1 = oj7.s1(this.a).X1(Long.valueOf(j));
        TLRPC.Chat M0 = oj7.s1(this.a).M0(Long.valueOf(-j));
        this.S1 = wlc.v(X1);
        this.R1 = bf2.V(M0);
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        this.k1.setTitle(E0());
        p0(gyb.U6);
        FrameLayout frameLayout = new FrameLayout(context);
        this.Q1 = frameLayout;
        frameLayout.setPadding(0, bm.M(3.0f), 0, bm.M(3.0f));
        frameLayout.setLayoutParams(new tg9(-1, -2));
        k49 k49Var3 = new k49(context, null);
        if (M0 != null) {
            k49Var = k49Var3;
            i = -1;
            k49Var.z(M0, null, M0.title, ki6.H(' ', "Members", M0.participants_count), false, false);
        } else {
            k49Var = k49Var3;
            i = -1;
            if (X1 != null) {
                i2 = -1;
                k49Var2 = k49Var;
                k49Var2.z(X1, null, si3.l(X1), ki6.M0(2131753143, null), false, false);
                frameLayout.addView(k49Var2, l3f.c(-2.0f, i2));
                gg9 gg9Var = this.j1;
                int i3 = this.s0;
                gg9Var.setPadding(i3, 0, i3, bm.M(64.0f) + bm.n);
                this.j1.y1();
                this.j1.setClipToPadding(false);
                this.j1.setOnItemClickListener(new u(this, (byte) 15));
                o61 o61Var = new o61(this.H0, context, true);
                if (chat == null) {
                    o61Var.setText(ki6.M0(bf2.w(27, chat) ? 2131751933 : 2131751930, null));
                } else {
                    o61Var.setText(ki6.M0(2131751898, null));
                }
                o61Var.f();
                o61Var.setOnClickListener(new c0(this, cncVar, chat, (byte) 25));
                this.b.addView(o61Var, l3f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(12.0f) + bm.n));
                this.O1.O(false);
            }
        }
        i2 = i;
        k49Var2 = k49Var;
        frameLayout.addView(k49Var2, l3f.c(-2.0f, i2));
        gg9 gg9Var2 = this.j1;
        int i32 = this.s0;
        gg9Var2.setPadding(i32, 0, i32, bm.M(64.0f) + bm.n);
        this.j1.y1();
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new u(this, (byte) 15));
        o61 o61Var2 = new o61(this.H0, context, true);
        if (chat == null) {
        }
        o61Var2.f();
        o61Var2.setOnClickListener(new c0(this, cncVar, chat, (byte) 25));
        this.b.addView(o61Var2, l3f.f(48.0f, -1, 80, bm.M(12.0f) + this.s0, 0, bm.M(12.0f) + this.s0, bm.M(12.0f) + bm.n));
        this.O1.O(false);
    }

    @Override // wz0
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(this.j1, getContext(), this.a, 0, false, new la2(this, (byte) 7), this.H0);
        this.O1 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return ki6.M0(this.S1 ? 2131751941 : 2131751936, null);
    }

    public final void T0(cnc cncVar, boolean z, boolean z2) {
        if (z2 && !z && !this.S1) {
            dk.M(getContext(), this.H0, ki6.M0(2131751929, null), ki6.M0(this.R1 ? 2131751932 : 2131751931, null), ki6.M0(2131754479, null), new sg7((Object) this, (Object) cncVar, z, (byte) 15)).show();
        } else {
            cncVar.a(Boolean.valueOf(z));
            dismiss();
        }
    }

    public final void U0(boolean z) {
        boolean z2;
        if (this.P1 != z) {
            this.P1 = z;
            int i = this.T1 + 1;
            gg9 gg9Var = this.j1;
            View a1 = gg9Var.a1(i);
            if (a1 instanceof mb9) {
                ((mb9) a1).a(!z);
                z2 = false;
            } else {
                z2 = true;
            }
            View a12 = gg9Var.a1(this.T1 + 2);
            if (a12 instanceof mb9) {
                ((mb9) a12).a(z);
            } else {
                z2 = true;
            }
            if (z2) {
                this.O1.O(true);
            }
        }
    }
}
