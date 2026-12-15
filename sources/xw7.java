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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xw7 extends vy0 implements kv7 {
    public final ww7 h1;
    public final db9 i1;
    public qmc j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public xw7(Context context, boolean z, qmc qmcVar) {
        super(context, false);
        this.j1 = qmcVar;
        final byte b = 1;
        LinearLayout i = ms9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        db9 db9Var = new db9(context);
        this.i1 = db9Var;
        db9Var.setScaleType(ImageView.ScaleType.CENTER);
        db9Var.f(R.raw.silent_unmute, 46, 46, null);
        db9Var.d();
        int M = bm.M(72.0f);
        int i2 = vxb.xi;
        ShapeDrawable H = vxb.H(M, vxb.v0(null, i2, false));
        tyb M2 = xyb.M(i2);
        db9Var.setBackground(H);
        xyb.j(db9Var, H, M2, null, null);
        frameLayout.addView(db9Var, x2f.e(72, 72, 17));
        ww7 ww7Var = new ww7(context);
        this.h1 = ww7Var;
        frameLayout.addView(ww7Var, x2f.d(64, 32.0f, 49, 29.0f, 16.0f, 0.0f, 0.0f));
        ww7Var.a(0);
        final Object[] objArr = 0 == true ? 1 : 0;
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: vw7
            public final /* synthetic */ xw7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr;
                xw7 xw7Var = this.b;
                switch (b2) {
                    case 0:
                        db9 db9Var2 = xw7Var.i1;
                        if (!db9Var2.b()) {
                            db9Var2.setProgress(0.0f);
                            db9Var2.d();
                            break;
                        }
                        break;
                    default:
                        qmc qmcVar2 = xw7Var.j1;
                        if (qmcVar2 != null) {
                            qmcVar2.a(Boolean.TRUE);
                            xw7Var.j1 = null;
                        }
                        xw7Var.dismiss();
                        break;
                }
            }
        });
        i.addView(frameLayout, x2f.o(-1, ov7.u1));
        TextView textView = new TextView(context);
        int i3 = vxb.d5;
        xyb.X(textView, i3, null);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        textView.setText(fi6.M0(2131747528, null));
        textView.setPadding(bm.M(30.0f), 0, bm.M(30.0f), 0);
        i.addView(textView, x2f.o(-1, -2));
        TextView textView2 = new TextView(context);
        xyb.X(textView2, i3, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setText(fi6.M0(2131747529, null));
        textView2.setPadding(bm.M(30.0f), bm.M(10.0f), bm.M(30.0f), bm.M(21.0f));
        i.addView(textView2, x2f.o(-1, -2));
        i.addView(new b6(R.drawable.msg_message_s, context, fi6.M0(2131747532, null)), x2f.o(-1, -2));
        i.addView(new b6(R.drawable.msg_members_list2, context, fi6.M0(2131747531, null)), x2f.o(-1, -2));
        i.addView(new b6(R.drawable.msg_customize_s, context, fi6.M0(2131747530, null)), x2f.o(-1, -2));
        this.N = i;
        I(vxb.b5);
        TextView textView3 = new TextView(context);
        textView3.setText(fi6.M0(z ? 2131747526 : 2131747527, null));
        textView3.setGravity(17);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 14.0f);
        xyb.X(textView3, vxb.Bi, null);
        tv9 e = nxb.e(vxb.v0(null, i2, false), 24.0f);
        tyb M3 = xyb.M(i2);
        tyb e2 = xyb.e(i2);
        textView3.setBackground(e);
        xyb.j(textView3, e, M3, e2, null);
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: vw7
            public final /* synthetic */ xw7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                xw7 xw7Var = this.b;
                switch (b2) {
                    case 0:
                        db9 db9Var2 = xw7Var.i1;
                        if (!db9Var2.b()) {
                            db9Var2.setProgress(0.0f);
                            db9Var2.d();
                            break;
                        }
                        break;
                    default:
                        qmc qmcVar2 = xw7Var.j1;
                        if (qmcVar2 != null) {
                            qmcVar2.a(Boolean.TRUE);
                            xw7Var.j1 = null;
                        }
                        xw7Var.dismiss();
                        break;
                }
            }
        });
        i.addView(textView3, x2f.k(14.0f, 14.0f, 14.0f, 10.0f, -1, 48));
        for (int i4 = 0; i4 < 4; i4++) {
            try {
                ov7.f(i4).b(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    public static void y0() {
        long j = ij7.e1().getLong("askNotificationsDuration", 86400000L);
        long currentTimeMillis = System.currentTimeMillis() + j;
        long j2 = 259200000;
        if (j >= 259200000) {
            j2 = 604800000;
            if (j >= 604800000) {
                j2 = 2592000000L;
            }
        }
        ij7.e1().edit().putLong("askNotificationsAfter", currentTimeMillis).putLong("askNotificationsDuration", j2).apply();
    }

    public static boolean z0(Activity activity) {
        if (activity.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        long j = ij7.e1().getLong("askNotificationsAfter", -1L);
        if (j != -2) {
            return j < 0 || System.currentTimeMillis() >= j;
        }
        return false;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ij7.w5;
            if ((intValue & 256) >= 0) {
                int i4 = 0;
                for (int i5 = 0; i5 < 4; i5++) {
                    i4 += wl7.a0(i5).L;
                }
                if (this.h1.a(i4)) {
                    db9 db9Var = this.i1;
                    if (db9Var.b()) {
                        return;
                    }
                    db9Var.setProgress(0.0f);
                    db9Var.d();
                }
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        qmc qmcVar = this.j1;
        if (qmcVar != null) {
            qmcVar.a(Boolean.FALSE);
            this.j1 = null;
            y0();
        }
        for (int i = 0; i < 4; i++) {
            try {
                ov7.f(i).n(this, 2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        System.currentTimeMillis();
    }
}
