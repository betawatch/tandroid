// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xq7 extends my0 implements kp7 {
    public final wq7 l1;
    public final t49 m1;
    public rfc n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public xq7(Context context, boolean z, rfc rfcVar) {
        super(context, false);
        this.n1 = rfcVar;
        final byte b = 1;
        LinearLayout j = mk9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        t49 t49Var = new t49(context);
        this.m1 = t49Var;
        t49Var.setScaleType(ImageView.ScaleType.CENTER);
        t49Var.f(R.raw.silent_unmute, 46, 46, null);
        t49Var.d();
        int L = hm.L(72.0f);
        int i = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.w0(null, i, false));
        wrb M = asb.M(i);
        t49Var.setBackground(K);
        asb.j(t49Var, K, M, null, null);
        frameLayout.addView(t49Var, dve.e(72, 72, 17));
        wq7 wq7Var = new wq7(context);
        this.l1 = wq7Var;
        frameLayout.addView(wq7Var, dve.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        wq7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: vq7
            public final /* synthetic */ xq7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                xq7 xq7Var = this.b;
                switch (b2) {
                    case 0:
                        t49 t49Var2 = xq7Var.m1;
                        if (!t49Var2.b()) {
                            t49Var2.setProgress(0.0f);
                            t49Var2.d();
                            break;
                        }
                        break;
                    default:
                        rfc rfcVar2 = xq7Var.n1;
                        if (rfcVar2 != null) {
                            rfcVar2.a(Boolean.TRUE);
                            xq7Var.n1 = null;
                        }
                        xq7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(frameLayout, dve.o(-1, op7.u1));
        TextView textView = new TextView(context);
        int i2 = brb.j5;
        asb.X(textView, i2, null);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(nd6.M0(2131747581, null));
        textView.setPadding(hm.L(30.0f), 0, hm.L(30.0f), 0);
        j.addView(textView, dve.o(-1, -2));
        TextView textView2 = new TextView(context);
        asb.X(textView2, i2, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(nd6.M0(2131747582, null));
        textView2.setPadding(hm.L(30.0f), hm.L(10.0f), hm.L(30.0f), hm.L(21.0f));
        j.addView(textView2, dve.o(-1, -2));
        j.addView(new b6(R.drawable.msg_message_s, context, nd6.M0(2131747585, null)), dve.o(-1, -2));
        j.addView(new b6(R.drawable.msg_members_list2, context, nd6.M0(2131747584, null)), dve.o(-1, -2));
        j.addView(new b6(R.drawable.msg_customize_s, context, nd6.M0(2131747583, null)), dve.o(-1, -2));
        this.O = j;
        L(brb.h5);
        TextView textView3 = new TextView(context);
        textView3.setText(nd6.M0(z ? 2131747579 : 2131747580, null));
        textView3.setGravity(17);
        textView3.setTypeface(hm.o());
        textView3.setTextSize(1, 14.0f);
        asb.X(textView3, brb.Ji, null);
        hg0 e = sqb.e(brb.w0(null, i, false), 24.0f);
        wrb M2 = asb.M(i);
        wrb e2 = asb.e(i);
        textView3.setBackground(e);
        asb.j(textView3, e, M2, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: vq7
            public final /* synthetic */ xq7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                xq7 xq7Var = this.b;
                switch (b2) {
                    case 0:
                        t49 t49Var2 = xq7Var.m1;
                        if (!t49Var2.b()) {
                            t49Var2.setProgress(0.0f);
                            t49Var2.d();
                            break;
                        }
                        break;
                    default:
                        rfc rfcVar2 = xq7Var.n1;
                        if (rfcVar2 != null) {
                            rfcVar2.a(Boolean.TRUE);
                            xq7Var.n1 = null;
                        }
                        xq7Var.dismiss();
                        break;
                }
            }
        });
        j.addView(textView3, dve.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i3 = 0; i3 < 4; i3++) {
            try {
                op7.f(i3).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void E0() {
        long j = ye7.f1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        ye7.f1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean F0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = ye7.f1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ye7.t5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += nh7.a0(i5).L;
                }
                if (this.l1.a(i4)) {
                    t49 t49Var = this.m1;
                    if (t49Var.b()) {
                        return;
                    }
                    t49Var.setProgress(0.0f);
                    t49Var.d();
                }
            }
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        super.dismiss();
        rfc rfcVar = this.n1;
        if (rfcVar != null) {
            rfcVar.a(Boolean.FALSE);
            this.n1 = null;
            E0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                op7.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // my0, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
