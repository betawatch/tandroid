// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class x26 extends LinearLayout {
    public final tl5 a;
    public final tub b;
    public final tub c;
    public final fvb d;
    public final fvb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public x26(Context context, TLRPC.Chat chat) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        final byte b = 1;
        setOrientation(1);
        tl5 tl5Var = new tl5(context, 20);
        this.a = tl5Var;
        tl5Var.setText(fi6.M0(2131752260, null));
        xyb.h(vxb.X5, null, tl5Var);
        addView(tl5Var);
        tub tubVar = new tub(context, 20);
        this.b = tubVar;
        String M0 = fi6.M0(2131752259, null);
        boolean z = this.f;
        tubVar.f(M0, z, z);
        tubVar.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        tubVar.setOnClickListener(new View.OnClickListener(this) { // from class: u26
            public final /* synthetic */ x26 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                x26 x26Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = x26Var.f;
                        boolean z3 = !z2;
                        if (x26Var.b(z3, new w26(x26Var, x26Var.h, z2, b3))) {
                            x26Var.setJoinRequest(false);
                            x26Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = x26Var.h;
                        boolean z5 = !z4;
                        if (x26Var.a(z5, new v26(x26Var, z4, b3))) {
                            x26Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(tubVar);
        tub tubVar2 = new tub(context, 20);
        this.c = tubVar2;
        tubVar2.f(fi6.M0(2131752264, null), this.h, false);
        tubVar2.setPivotY(0.0f);
        tubVar2.setEnabled(chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users));
        tubVar2.setOnClickListener(new View.OnClickListener(this) { // from class: u26
            public final /* synthetic */ x26 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                x26 x26Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = x26Var.f;
                        boolean z3 = !z2;
                        if (x26Var.b(z3, new w26(x26Var, x26Var.h, z2, b3))) {
                            x26Var.setJoinRequest(false);
                            x26Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = x26Var.h;
                        boolean z5 = !z4;
                        if (x26Var.a(z5, new v26(x26Var, z4, b3))) {
                            x26Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(tubVar2);
        fvb fvbVar = new fvb(12, null, context);
        this.d = fvbVar;
        fvbVar.setText(fi6.M0(2131752258, null));
        addView(fvbVar);
        fvb fvbVar2 = new fvb(12, null, context);
        this.e = fvbVar2;
        fvbVar2.setText(fi6.M0(2131752263, null));
        addView(fvbVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        tubVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, v26 v26Var);

    public boolean b(boolean z, w26 w26Var) {
        return true;
    }

    public final void c(boolean z) {
        this.a.setVisibility(z ? 0 : 8);
        this.b.setVisibility(z ? 0 : 8);
        if (!z) {
            this.f = true;
            this.c.setVisibility(0);
            d(1.0f);
        }
        requestLayout();
    }

    public final void d(float f) {
        this.s = f;
        tub tubVar = this.c;
        tubVar.setAlpha(f);
        float f2 = 1.0f - f;
        tubVar.setTranslationY((-bm.M(16.0f)) * f2);
        tubVar.setScaleY(1.0f - (0.1f * f2));
        int M = tubVar.getMeasuredHeight() <= 0 ? bm.M(50.0f) : tubVar.getMeasuredHeight();
        fvb fvbVar = this.d;
        fvbVar.setAlpha(f2);
        float f3 = (-M) * f2;
        fvbVar.setTranslationY(((-bm.M(4.0f)) * f) + f3);
        fvb fvbVar2 = this.e;
        fvbVar2.setAlpha(f);
        fvbVar2.setTranslationY((bm.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        tub tubVar = this.b;
        if (tubVar.getVisibility() == 0) {
            int i6 = i3 - i;
            tl5 tl5Var = this.a;
            int measuredHeight = tl5Var.getMeasuredHeight();
            tl5Var.layout(0, 0, i6, measuredHeight);
            i5 = tubVar.getMeasuredHeight() + measuredHeight;
            tubVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        tub tubVar2 = this.c;
        int measuredHeight2 = tubVar2.getMeasuredHeight() + i5;
        tubVar2.layout(0, i5, i7, measuredHeight2);
        fvb fvbVar = this.d;
        fvbVar.layout(0, measuredHeight2, i7, fvbVar.getMeasuredHeight() + measuredHeight2);
        fvb fvbVar2 = this.e;
        fvbVar2.layout(0, measuredHeight2, i7, fvbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        tl5 tl5Var = this.a;
        int i3 = this.w;
        tl5Var.measure(i, i3);
        tub tubVar = this.b;
        tubVar.measure(i, i3);
        tub tubVar2 = this.c;
        tubVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (tubVar.getVisibility() == 0) {
            measuredHeight = (tubVar2.getMeasuredHeight() * this.s) + tubVar.getMeasuredHeight() + tl5Var.getMeasuredHeight();
        } else {
            measuredHeight = tubVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + bm.X1(this.s, r3.getMeasuredHeight(), r4.getMeasuredHeight())), TLObject.FLAG_30));
    }

    public void setChat(TLRPC.Chat chat) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.n = chat;
        boolean z = true;
        this.b.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        TLRPC.Chat chat2 = this.n;
        if (!chat2.creator && ((tL_chatAdminRights = chat2.admin_rights) == null || !tL_chatAdminRights.ban_users)) {
            z = false;
        }
        this.c.setEnabled(z);
    }

    public void setJoinRequest(boolean z) {
        this.h = z;
        this.c.setChecked(z);
    }

    public void setJoinToSend(boolean z) {
        this.f = z;
        tub tubVar = this.b;
        tubVar.setChecked(z);
        tubVar.setDivider(this.f);
        boolean z2 = this.h;
        tub tubVar2 = this.c;
        tubVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(f73.f);
        this.r.addUpdateListener(new kd4((Object) this, (byte) 26));
        this.r.addListener(new nx4((Object) this, (byte) 16));
        tubVar2.setVisibility(0);
        this.r.start();
    }
}
