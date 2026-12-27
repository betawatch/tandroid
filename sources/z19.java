// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z19 extends j19 {
    public final ArrayList K2;

    public z19(e eVar, int i, ArrayList arrayList, bqd bqdVar) {
        super(eVar, i, null, null, null, bqdVar);
        ArrayList arrayList2 = new ArrayList();
        this.K2 = arrayList2;
        arrayList2.addAll(arrayList);
        b1();
        this.U0 = false;
        this.w0 = false;
        this.u0 = 0;
        p8 p8Var = new p8(getContext(), this.K0);
        p8Var.setOnClickListener(new py8(this, (byte) 4));
        p8Var.setCloseStyle(true);
        this.b.addView(p8Var, hyg.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        pn9 pn9Var = this.m1;
        int i2 = this.v0;
        pn9Var.setPadding(i2, 0, i2, an.M(64.0f));
        Context context = getContext();
        int i3 = y19.f;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, hyg.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            y19 y19Var = new y19(context, 47.0f);
            y19Var.d = false;
            TLRPC.User user = (TLRPC.User) arrayList2.get(0);
            je0 je0Var = y19Var.e;
            je0Var.q(user);
            y19Var.a.g(user, je0Var);
            frameLayout2.addView(y19Var, 0, hyg.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, hyg.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                TLRPC.User user2 = (TLRPC.User) arrayList2.get(i5);
                y19 y19Var2 = new y19(context, 41.5f);
                je0 je0Var2 = y19Var2.e;
                je0Var2.q(user2);
                y19Var2.a.g(user2, je0Var2);
                frameLayout2.addView(y19Var2, 0, hyg.e(83, 83, 17));
                y19Var2.setTranslationX(an.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    x19 x19Var = y19Var2.b;
                    x19Var.setAlpha(1.0f);
                    x19Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * an.M(14.5f));
        }
        this.v2 = frameLayout;
        D();
    }

    public static void c1(ArrayList arrayList) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        z19 z19Var = new z19(R, aee.w0, arrayList, R.getResourceProvider());
        z19Var.D2 = true;
        z19Var.E2 = true;
        z19Var.show();
    }

    @Override // j19
    public final void U0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new sk((byte) 9));
            view.setClipToOutline(true);
            hrd.h(fqd.U6, this.K0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -an.M(6.0f);
        }
    }

    @Override // j19
    public final void V0(tqd tqdVar) {
        View view = this.v2;
        ArrayList arrayList = this.K2;
        tqdVar.addView(view, hyg.k(0.0f, arrayList.size() == 1 ? 28.0f : 34.0f, 0.0f, arrayList.size() == 1 ? 9.0f : 14.0f, -1, arrayList.size() == 1 ? 94 : 83));
    }

    @Override // j19
    public final void a1(boolean z) {
        String a0;
        this.I2[0].setTextSize(1, 20.0f);
        this.J2.setPadding(an.M(30.0f), 0, an.M(30.0f), 0);
        this.J2.setLineSpacing(an.M(2.0f), 1.0f);
        nj6 nj6Var = this.I2[0];
        ArrayList arrayList = this.K2;
        nj6Var.setText(oo6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).bottomMargin = an.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).topMargin = an.M(4.0f);
        int size = arrayList.size();
        if (size == 1) {
            a0 = oo6.a0(null, null, 2131749342, oo6.a0(null, null, 2131749344, nee.k((TLRPC.User) arrayList.get(0), true)));
        } else if (size == 2) {
            a0 = oo6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749342, oo6.a0("GiftPremiumUsersTwo", null, 2131749337, nee.k((TLRPC.User) arrayList.get(0), true), nee.k((TLRPC.User) arrayList.get(1), true)));
        } else if (size != 3) {
            a0 = oo6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", oo6.a0("GiftPremiumUsersThree", null, 2131749338, nee.k((TLRPC.User) arrayList.get(0), true), nee.k((TLRPC.User) arrayList.get(1), true), nee.k((TLRPC.User) arrayList.get(2), true)));
        } else {
            a0 = oo6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749342, oo6.a0("GiftPremiumUsersThree", null, 2131749338, nee.k((TLRPC.User) arrayList.get(0), true), nee.k((TLRPC.User) arrayList.get(1), true), nee.k((TLRPC.User) arrayList.get(2), true)));
        }
        this.J2.setText(an.X2(a0));
        this.J2.append("\n");
        this.J2.append("\n");
        int size2 = arrayList.size();
        nj6 nj6Var2 = this.J2;
        if (size2 == 1) {
            nj6Var2.append(an.X2(oo6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749357, nee.k((TLRPC.User) arrayList.get(0), true))));
        } else {
            nj6Var2.append(an.X2(oo6.M0(2131749358, "GiftPremiumGiftsSentStatus")));
        }
    }

    @Override // j19
    public final void b1() {
        this.Z1 = 1;
        this.a2 = 0;
        this.d2 = 1;
        int size = this.R1.size();
        int i = 1 + size;
        this.e2 = i;
        this.Z1 = size + 2;
        this.h2 = i;
    }
}
