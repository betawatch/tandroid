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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z38 extends d01 implements m28 {
    public final y38 k1;
    public final ti9 l1;
    public ege m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z38(Context context, boolean z, ege egeVar) {
        super(context, false);
        this.m1 = egeVar;
        final byte b = 1;
        LinearLayout j = dd9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        ti9 ti9Var = new ti9(context);
        this.l1 = ti9Var;
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        ti9Var.f(R.raw.silent_unmute, 46, 46, null);
        ti9Var.d();
        int M = an.M(72.0f);
        int i = fqd.xi;
        ShapeDrawable I = fqd.I(M, fqd.v0(null, i, false));
        drd M2 = hrd.M(i);
        ti9Var.setBackground(I);
        hrd.j(ti9Var, I, M2, null, null);
        frameLayout.addView(ti9Var, hyg.e(72, 72, 17));
        y38 y38Var = new y38(context);
        this.k1 = y38Var;
        frameLayout.addView(y38Var, hyg.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        y38Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: x38
            public final /* synthetic */ z38 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                z38 z38Var = this.b;
                switch (b2) {
                    case 0:
                        ti9 ti9Var2 = z38Var.l1;
                        if (!ti9Var2.b()) {
                            ti9Var2.setProgress(0.0f);
                            ti9Var2.d();
                            break;
                        }
                        break;
                    default:
                        ege egeVar2 = z38Var.m1;
                        if (egeVar2 != null) {
                            egeVar2.a(Boolean.TRUE);
                            z38Var.m1 = null;
                        }
                        z38Var.dismiss();
                        break;
                }
            }
        });
        j.addView(frameLayout, hyg.o(-1, q28.u1));
        TextView textView = new TextView(context);
        int i2 = fqd.d5;
        hrd.X(textView, i2, null);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(oo6.M0(2131747451, null));
        textView.setPadding(an.M(30.0f), 0, an.M(30.0f), 0);
        j.addView(textView, hyg.o(-1, -2));
        TextView textView2 = new TextView(context);
        hrd.X(textView2, i2, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(oo6.M0(2131747452, null));
        textView2.setPadding(an.M(30.0f), an.M(10.0f), an.M(30.0f), an.M(21.0f));
        j.addView(textView2, hyg.o(-1, -2));
        j.addView(new b6(R.drawable.msg_message_s, context, oo6.M0(2131747455, null)), hyg.o(-1, -2));
        j.addView(new b6(R.drawable.msg_members_list2, context, oo6.M0(2131747454, null)), hyg.o(-1, -2));
        j.addView(new b6(R.drawable.msg_customize_s, context, oo6.M0(2131747453, null)), hyg.o(-1, -2));
        this.Q = j;
        G(fqd.b5);
        TextView textView3 = new TextView(context);
        textView3.setText(oo6.M0(z ? 2131747449 : 2131747450, null));
        textView3.setGravity(17);
        textView3.setTypeface(an.o());
        textView3.setTextSize(1, 14.0f);
        hrd.X(textView3, fqd.Bi, null);
        f3a e = xpd.e(fqd.v0(null, i, false), 24.0f);
        drd M3 = hrd.M(i);
        drd e2 = hrd.e(i);
        textView3.setBackground(e);
        hrd.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: x38
            public final /* synthetic */ z38 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                z38 z38Var = this.b;
                switch (b2) {
                    case 0:
                        ti9 ti9Var2 = z38Var.l1;
                        if (!ti9Var2.b()) {
                            ti9Var2.setProgress(0.0f);
                            ti9Var2.d();
                            break;
                        }
                        break;
                    default:
                        ege egeVar2 = z38Var.m1;
                        if (egeVar2 != null) {
                            egeVar2.a(Boolean.TRUE);
                            z38Var.m1 = null;
                        }
                        z38Var.dismiss();
                        break;
                }
            }
        });
        j.addView(textView3, hyg.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i3 = 0; i3 < 4; i3++) {
            try {
                q28.f(i3).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean A0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = wp7.g1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    public static void z0() {
        long j = wp7.g1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        wp7.g1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = wp7.A5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += ms7.b0(i5).O;
                }
                if (this.k1.a(i4)) {
                    ti9 ti9Var = this.l1;
                    if (ti9Var.b()) {
                        return;
                    }
                    ti9Var.setProgress(0.0f);
                    ti9Var.d();
                }
            }
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        ege egeVar = this.m1;
        if (egeVar != null) {
            egeVar.a(Boolean.FALSE);
            this.m1 = null;
            z0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                q28.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
