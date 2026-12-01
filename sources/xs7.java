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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xs7 extends yx0 implements jr7 {
    public final ws7 h1;
    public final u69 i1;
    public shc j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public xs7(Context context, boolean z, shc shcVar) {
        super(context, false);
        this.j1 = shcVar;
        final byte b = 1;
        LinearLayout i = mm9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        u69 u69Var = new u69(context);
        this.i1 = u69Var;
        u69Var.setScaleType(ImageView.ScaleType.CENTER);
        u69Var.f(R.raw.silent_unmute, 46, 46, null);
        u69Var.d();
        int M = gl.M(72.0f);
        int i2 = ctb.Fi;
        ShapeDrawable K = ctb.K(M, ctb.w0(null, i2, false));
        wtb M2 = aub.M(i2);
        u69Var.setBackground(K);
        aub.j(u69Var, K, M2, null, null);
        frameLayout.addView(u69Var, uxe.e(72, 72, 17));
        ws7 ws7Var = new ws7(context);
        this.h1 = ws7Var;
        frameLayout.addView(ws7Var, uxe.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        ws7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: us7
            public final /* synthetic */ xs7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                xs7 xs7Var = this.b;
                switch (b2) {
                    case 0:
                        u69 u69Var2 = xs7Var.i1;
                        if (!u69Var2.b()) {
                            u69Var2.setProgress(0.0f);
                            u69Var2.d();
                            break;
                        }
                        break;
                    default:
                        shc shcVar2 = xs7Var.j1;
                        if (shcVar2 != null) {
                            shcVar2.a(Boolean.TRUE);
                            xs7Var.j1 = null;
                        }
                        xs7Var.dismiss();
                        break;
                }
            }
        });
        i.addView(frameLayout, uxe.o(-1, nr7.u1));
        TextView textView = new TextView(context);
        int i3 = ctb.j5;
        aub.X(textView, i3, null);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(ve6.M0(2131747605, null));
        textView.setPadding(gl.M(30.0f), 0, gl.M(30.0f), 0);
        i.addView(textView, uxe.o(-1, -2));
        TextView textView2 = new TextView(context);
        aub.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(ve6.M0(2131747606, null));
        textView2.setPadding(gl.M(30.0f), gl.M(10.0f), gl.M(30.0f), gl.M(21.0f));
        i.addView(textView2, uxe.o(-1, -2));
        i.addView(new b6(R.drawable.msg_message_s, context, ve6.M0(2131747609, null)), uxe.o(-1, -2));
        i.addView(new b6(R.drawable.msg_members_list2, context, ve6.M0(2131747608, null)), uxe.o(-1, -2));
        i.addView(new b6(R.drawable.msg_customize_s, context, ve6.M0(2131747607, null)), uxe.o(-1, -2));
        this.N = i;
        I(ctb.h5);
        TextView textView3 = new TextView(context);
        textView3.setText(ve6.M0(z ? 2131747603 : 2131747604, null));
        textView3.setGravity(17);
        textView3.setTypeface(gl.o());
        textView3.setTextSize(1, 14.0f);
        aub.X(textView3, ctb.Ji, null);
        rf0 e = usb.e(ctb.w0(null, i2, false), 24.0f);
        wtb M3 = aub.M(i2);
        wtb e2 = aub.e(i2);
        textView3.setBackground(e);
        aub.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: us7
            public final /* synthetic */ xs7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                xs7 xs7Var = this.b;
                switch (b2) {
                    case 0:
                        u69 u69Var2 = xs7Var.i1;
                        if (!u69Var2.b()) {
                            u69Var2.setProgress(0.0f);
                            u69Var2.d();
                            break;
                        }
                        break;
                    default:
                        shc shcVar2 = xs7Var.j1;
                        if (shcVar2 != null) {
                            shcVar2.a(Boolean.TRUE);
                            xs7Var.j1 = null;
                        }
                        xs7Var.dismiss();
                        break;
                }
            }
        });
        i.addView(textView3, uxe.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                nr7.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = fg7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        fg7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = fg7.e1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = fg7.s5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += vi7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    u69 u69Var = this.i1;
                    if (u69Var.b()) {
                        return;
                    }
                    u69Var.setProgress(0.0f);
                    u69Var.d();
                }
            }
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        shc shcVar = this.j1;
        if (shcVar != null) {
            shcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                nr7.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // yx0, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
