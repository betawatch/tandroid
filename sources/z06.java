// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class z06 extends LinearLayout {
    public final vj5 a;
    public final osb b;
    public final osb c;
    public final atb d;
    public final atb e;
    public boolean f;
    public boolean h;
    public TLRPC.Chat n;
    public ValueAnimator r;
    public float s;
    public final int w;

    public z06(Context context, TLRPC.Chat chat) {
        super(context);
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        this.w = -2146483649;
        this.n = chat;
        this.f = chat.join_to_send;
        this.h = chat.join_request;
        final byte b = 1;
        setOrientation(1);
        vj5 vj5Var = new vj5(context, 20);
        this.a = vj5Var;
        vj5Var.setText(fg6.M0(2131752259, null));
        qwb.h(svb.d6, null, vj5Var);
        addView(vj5Var);
        osb osbVar = new osb(context, 20);
        this.b = osbVar;
        String M0 = fg6.M0(2131752258, null);
        boolean z = this.f;
        osbVar.f(M0, z, z);
        osbVar.setEnabled(chat.creator || ((tL_chatAdminRights2 = chat.admin_rights) != null && tL_chatAdminRights2.ban_users));
        osbVar.setOnClickListener(new View.OnClickListener(this) { // from class: w06
            public final /* synthetic */ z06 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = r2;
                z06 z06Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = z06Var.f;
                        boolean z3 = !z2;
                        if (z06Var.b(z3, new y06(z06Var, z06Var.h, z2, b3))) {
                            z06Var.setJoinRequest(false);
                            z06Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = z06Var.h;
                        boolean z5 = !z4;
                        if (z06Var.a(z5, new x06(z06Var, z4, b3))) {
                            z06Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(osbVar);
        osb osbVar2 = new osb(context, 20);
        this.c = osbVar2;
        osbVar2.f(fg6.M0(2131752263, null), this.h, false);
        osbVar2.setPivotY(0.0f);
        osbVar2.setEnabled(chat.creator || ((tL_chatAdminRights = chat.admin_rights) != null && tL_chatAdminRights.ban_users));
        osbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: w06
            public final /* synthetic */ z06 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                z06 z06Var = this.b;
                byte b3 = 0;
                switch (b2) {
                    case 0:
                        boolean z2 = z06Var.f;
                        boolean z3 = !z2;
                        if (z06Var.b(z3, new y06(z06Var, z06Var.h, z2, b3))) {
                            z06Var.setJoinRequest(false);
                            z06Var.setJoinToSend(z3);
                            break;
                        }
                        break;
                    default:
                        boolean z4 = z06Var.h;
                        boolean z5 = !z4;
                        if (z06Var.a(z5, new x06(z06Var, z4, b3))) {
                            z06Var.setJoinRequest(z5);
                            break;
                        }
                        break;
                }
            }
        });
        addView(osbVar2);
        atb atbVar = new atb(12, null, context);
        this.d = atbVar;
        atbVar.setText(fg6.M0(2131752257, null));
        addView(atbVar);
        atb atbVar2 = new atb(12, null, context);
        this.e = atbVar2;
        atbVar2.setText(fg6.M0(2131752262, null));
        addView(atbVar2);
        boolean z2 = this.f;
        this.s = z2 ? 1.0f : 0.0f;
        osbVar2.setVisibility(z2 ? (byte) 0 : (byte) 8);
        d(this.s);
    }

    public abstract boolean a(boolean z, x06 x06Var);

    public boolean b(boolean z, y06 y06Var) {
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
        osb osbVar = this.c;
        osbVar.setAlpha(f);
        float f2 = 1.0f - f;
        osbVar.setTranslationY((-ul.M(16.0f)) * f2);
        osbVar.setScaleY(1.0f - (0.1f * f2));
        int M = osbVar.getMeasuredHeight() <= 0 ? ul.M(50.0f) : osbVar.getMeasuredHeight();
        atb atbVar = this.d;
        atbVar.setAlpha(f2);
        float f3 = (-M) * f2;
        atbVar.setTranslationY(((-ul.M(4.0f)) * f) + f3);
        atb atbVar2 = this.e;
        atbVar2.setAlpha(f);
        atbVar2.setTranslationY((ul.M(4.0f) * f2) + f3);
        requestLayout();
    }

    public float getBottomInfoMargin() {
        return (this.e.getAlpha() * r2.getHeight()) + (this.d.getAlpha() * r0.getHeight());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        osb osbVar = this.b;
        if (osbVar.getVisibility() == 0) {
            int i6 = i3 - i;
            vj5 vj5Var = this.a;
            int measuredHeight = vj5Var.getMeasuredHeight();
            vj5Var.layout(0, 0, i6, measuredHeight);
            i5 = osbVar.getMeasuredHeight() + measuredHeight;
            osbVar.layout(0, measuredHeight, i6, i5);
        } else {
            i5 = 0;
        }
        int i7 = i3 - i;
        osb osbVar2 = this.c;
        int measuredHeight2 = osbVar2.getMeasuredHeight() + i5;
        osbVar2.layout(0, i5, i7, measuredHeight2);
        atb atbVar = this.d;
        atbVar.layout(0, measuredHeight2, i7, atbVar.getMeasuredHeight() + measuredHeight2);
        atb atbVar2 = this.e;
        atbVar2.layout(0, measuredHeight2, i7, atbVar2.getMeasuredHeight() + measuredHeight2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float measuredHeight;
        vj5 vj5Var = this.a;
        int i3 = this.w;
        vj5Var.measure(i, i3);
        osb osbVar = this.b;
        osbVar.measure(i, i3);
        osb osbVar2 = this.c;
        osbVar2.measure(i, i3);
        this.d.measure(i, i3);
        this.e.measure(i, i3);
        if (osbVar.getVisibility() == 0) {
            measuredHeight = (osbVar2.getMeasuredHeight() * this.s) + osbVar.getMeasuredHeight() + vj5Var.getMeasuredHeight();
        } else {
            measuredHeight = osbVar2.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (measuredHeight + ul.W1(this.s, r3.getMeasuredHeight(), r4.getMeasuredHeight())), TLObject.FLAG_30));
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
        osb osbVar = this.b;
        osbVar.setChecked(z);
        osbVar.setDivider(this.f);
        boolean z2 = this.h;
        osb osbVar2 = this.c;
        osbVar2.setChecked(z2);
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, this.f ? 1.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(200L);
        this.r.setInterpolator(n63.f);
        this.r.addUpdateListener(new dc4((Object) this, (byte) 24));
        this.r.addListener(new xw4((Object) this, (byte) 13));
        osbVar2.setVisibility(0);
        this.r.start();
    }
}
