// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z61 extends mce implements m28 {
    public String H;
    public TLRPC.InputDocument I;
    public boolean J;
    public String K;
    public String L;
    public long M;
    public boolean N;
    public boolean O;
    public y61 P;
    public r3b f;
    public v61 h;
    public u61 n;
    public hba r;
    public x61 s;
    public x61 w;
    public TLRPC.Document y;
    public final s61 e = new s61(this, 1);
    public boolean x = true;

    public z61() {
        c57 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.C0;
        mediaDataController.q1();
        this.y = document;
        this.O = q0();
    }

    @Override // mce, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        an.a3(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new u61(context, this.currentAccount, this.y, getResourceProvider());
        v61 v61Var = new v61(this, context);
        this.h = v61Var;
        v61Var.setWillNotDraw(false);
        this.r = fqd.f0(an.M(16.0f), this.n, this.h, getResourceProvider());
        w61 w61Var = new w61(context, (byte) 0);
        w61Var.setScaleType(ImageView.ScaleType.MATRIX);
        w61Var.setImageDrawable(n29.d(null, this.currentAccount, getUserConfig().e(), fqd.I.o()));
        this.h.addView(w61Var, hyg.e(-1, -1, q28.D1));
        this.h.addView(this.n, hyg.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        x61 x61Var = new x61(this, context, oo6.M0(2131752661, null), getMessagesController().r4.A2.f(), this.resourceProvider, (byte) 0);
        this.s = x61Var;
        x61Var.r = true;
        x61Var.setShowLimitOnFocus(true);
        x61 x61Var2 = this.s;
        int i = fqd.X5;
        hrd.h(i, getResourceProvider(), x61Var2);
        this.s.setDivider(true);
        x61 x61Var3 = this.s;
        x61Var3.getClass();
        x61Var3.d(new wa2(x61Var3, b));
        x61 x61Var4 = new x61(this, context, oo6.M0(2131752665, null), getMessagesController().r4.B2.f(), this.resourceProvider, (byte) 1);
        this.w = x61Var4;
        x61Var4.setShowLimitOnFocus(true);
        hrd.h(i, getResourceProvider(), this.w);
        this.w.setDivider(true);
        x61 x61Var5 = this.w;
        x61Var5.getClass();
        x61Var5.d(new wa2(x61Var5, b));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.j3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 13));
        this.f = this.simpleActionBar.D(1, oo6.M0(2131745508, null), null, null);
        o0(false);
        this.a.addOnLayoutChangeListener(new zy0(this, b));
        this.a.l(new x(this, (byte) 11));
        za zaVar = this.a;
        zaVar.l3 = true;
        zaVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        t0();
        new ia6(this.fragmentView, false, new xi2(this, (byte) 9));
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.G0) {
            t0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mce
    public final void h0(ArrayList arrayList, kce kceVar) {
        arrayList.add(zae.k(this.h));
        arrayList.add(zae.v(oo6.M0(2131752667, null)));
        arrayList.add(zae.k(this.s));
        arrayList.add(zae.k(this.w));
        if (this.x) {
            arrayList.add(zae.f(oo6.M0(2131752663, null), oo6.M0(2131752662, null), 1));
        } else if (this.H != null) {
            String M0 = oo6.M0(2131752663, null);
            String str = this.H;
            zae zaeVar = new zae(3);
            zaeVar.d = 1;
            zaeVar.m = M0;
            zaeVar.H = str;
            arrayList.add(zaeVar);
        } else {
            String M02 = oo6.M0(2131752663, null);
            TLRPC.Document document = this.y;
            zae zaeVar2 = new zae(3);
            zaeVar2.d = 1;
            zaeVar2.m = M02;
            zaeVar2.H = document;
            arrayList.add(zaeVar2);
        }
        arrayList.add(zae.E(oo6.M0(2131752666, null)));
        boolean q0 = q0();
        this.O = !q0;
        if (!q0) {
            arrayList.add(zae.E(null));
            zae e = zae.e(2, oo6.M0(2131752664, null));
            e.s = true;
            arrayList.add(e);
        }
        zae zaeVar3 = new zae(8);
        zaeVar3.m = null;
        arrayList.add(zaeVar3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mce
    public final void j0(zae zaeVar, View view) {
        int i = zaeVar.d;
        byte b = 1;
        if (i == 1) {
            x34 x34Var = new x34(getResourceProvider(), getParentActivity(), true, true);
            x34Var.x1 = new z21(this, view, b);
            x34Var.y1 = new s61(this, 0 == true ? 1 : 0);
            for (View view2 : x34Var.o1.getViewPages()) {
                if (view2 instanceof m34) {
                    l34 l34Var = ((m34) view2).c;
                    if (l34Var.L == null) {
                        l34Var.D(null);
                    }
                }
            }
            showDialog(x34Var);
            return;
        }
        if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            an.x1(this.s.d);
            an.x1(this.w.d);
            this.x = true;
            this.n.c("", "");
            u61 u61Var = this.n;
            c57 e0 = c57.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            this.y = document;
            u61Var.setSticker(document);
            s61 s61Var = this.e;
            an.r(s61Var);
            an.i3(s61Var, 5000L);
            o0(true);
        }
    }

    public final void o0(boolean z) {
        if (this.f != null) {
            this.f.a(p0(), z);
            za zaVar = this.a;
            if (zaVar == null || zaVar.j3 == null || this.O == (!q0())) {
                return;
            }
            za zaVar2 = this.a;
            if (zaVar2 != null && zaVar2.getChildCount() > 0) {
                View view = null;
                int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i2 = -1;
                for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                    int U = RecyclerView.U(this.a.getChildAt(i3));
                    View childAt = this.a.getChildAt(i3);
                    if (U != -1 && childAt.getTop() < i) {
                        i = childAt.getTop();
                        i2 = U;
                        view = childAt;
                    }
                }
                if (view != null) {
                    this.c = i2;
                    int top = view.getTop();
                    this.d = top;
                    if (this.c == 0 && top > an.M(88.0f)) {
                        this.d = an.M(88.0f);
                    }
                    this.a.i3.g1(i2, view.getTop() - this.a.getPaddingTop());
                }
            }
            this.a.j3.O(true);
            int i4 = this.c;
            if (i4 >= 0) {
                za zaVar3 = this.a;
                zaVar3.i3.g1(i4, this.d - zaVar3.getPaddingTop());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!p0()) {
            return super.onBackPressed(z);
        }
        final byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = oo6.M0(2131743284, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131752660, null);
            alertDialog$Builder.j(oo6.M0(2131754169, null), new ve(this) { // from class: t61
                public final /* synthetic */ z61 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i) {
                    byte b2 = b;
                    z61 z61Var = this.b;
                    switch (b2) {
                        case 0:
                            z61Var.s0();
                            break;
                        default:
                            z61Var.finishFragment();
                            break;
                    }
                }
            });
            final byte b2 = 1;
            alertDialog$Builder.g(oo6.M0(2131747145, null), new ve(this) { // from class: t61
                public final /* synthetic */ z61 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i) {
                    byte b22 = b2;
                    z61 z61Var = this.b;
                    switch (b22) {
                        case 0:
                            z61Var.s0();
                            break;
                        default:
                            z61Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(dfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, q28.G0);
        c57.e0(this.currentAccount).E(0);
        c57.e0(this.currentAccount).Z0(false, true, false, 0);
        c57.e0(this.currentAccount).Z0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, q28.G0);
        super.onFragmentDestroy();
    }

    public final boolean p0() {
        TLRPC.Document document;
        String charSequence = this.s.getText().toString();
        String str = this.K;
        if (str == null) {
            str = "";
        }
        if (!TextUtils.equals(charSequence, str)) {
            return true;
        }
        String charSequence2 = this.w.getText().toString();
        String str2 = this.L;
        if (!TextUtils.equals(charSequence2, str2 != null ? str2 : "")) {
            return true;
        }
        boolean z = this.x;
        if (((z || (document = this.y) == null) ? 0L : document.id) == this.M) {
            return (z || this.I == null) ? false : true;
        }
        return true;
    }

    public final boolean q0() {
        x61 x61Var = this.s;
        if (x61Var == null || this.w == null) {
            return true;
        }
        return TextUtils.isEmpty(x61Var.getText()) && TextUtils.isEmpty(this.w.getText()) && this.x;
    }

    public final void r0() {
        z61 z61Var;
        g13.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() == null || getParentActivity() == null || this.P != null) {
            z61Var = this;
        } else {
            z61Var = this;
            y61 y61Var = new y61(z61Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            z61Var.P = y61Var;
            y61Var.g3 = new xef((Object) z61Var, (byte) 13);
        }
        z61Var.P.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        z61Var.P.X0(1, false);
        y61 y61Var2 = z61Var.P;
        y61Var2.b3 = true;
        y61Var2.a0(new d(z61Var, (byte) 20));
        z61Var.P.v0();
        y61 y61Var3 = z61Var.P;
        y61Var3.C0 = null;
        if (z61Var.visibleDialog != null) {
            y61Var3.show();
        } else {
            z61Var.showDialog(y61Var3);
        }
    }

    public final void s0() {
        TLRPC.Document document;
        r3b r3bVar = this.f;
        if (r3bVar.y.f) {
            return;
        }
        r3bVar.b(true);
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        otc otcVar = new otc();
        TLRPC.TL_inputDocument tL_inputDocument = null;
        if (!q0()) {
            TL_account.TL_inputBusinessIntro tL_inputBusinessIntro = new TL_account.TL_inputBusinessIntro();
            otcVar.intro = tL_inputBusinessIntro;
            tL_inputBusinessIntro.title = this.s.getText().toString();
            otcVar.intro.description = this.w.getText().toString();
            if (!this.x && (this.y != null || this.I != null)) {
                TL_account.TL_inputBusinessIntro tL_inputBusinessIntro2 = otcVar.intro;
                tL_inputBusinessIntro2.flags |= 1;
                TLRPC.InputDocument inputDocument = this.I;
                if (inputDocument != null) {
                    tL_inputBusinessIntro2.sticker = inputDocument;
                } else {
                    wp7 messagesController = getMessagesController();
                    TLRPC.Document document2 = this.y;
                    messagesController.getClass();
                    if (document2 != null) {
                        tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_inputDocument.id = document2.id;
                        tL_inputDocument.access_hash = document2.access_hash;
                        byte[] bArr = document2.file_reference;
                        tL_inputDocument.file_reference = bArr;
                        if (bArr == null) {
                            tL_inputDocument.file_reference = new byte[0];
                        }
                    }
                    tL_inputBusinessIntro2.sticker = tL_inputDocument;
                }
            }
            if (c2 != null) {
                c2.flags2 |= 16;
                TL_account.TL_businessIntro tL_businessIntro = new TL_account.TL_businessIntro();
                c2.business_intro = tL_businessIntro;
                TL_account.TL_inputBusinessIntro tL_inputBusinessIntro3 = otcVar.intro;
                tL_businessIntro.title = tL_inputBusinessIntro3.title;
                tL_businessIntro.description = tL_inputBusinessIntro3.description;
                if (!this.x && (document = this.y) != null) {
                    tL_businessIntro.flags |= 1;
                    tL_businessIntro.sticker = document;
                }
            }
        } else if (c2 != null) {
            c2.flags2 &= -17;
            c2.business_intro = null;
        }
        getConnectionsManager().sendRequest(otcVar, new sg(this, (byte) 9));
        getMessagesStorage().q2(c2, false);
    }

    public final void t0() {
        TLRPC.Document document;
        kce kceVar;
        if (this.N) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessIntro tL_businessIntro = c2.business_intro;
        x61 x61Var = this.s;
        if (tL_businessIntro != null) {
            String str = tL_businessIntro.title;
            this.K = str;
            x61Var.setText(str);
            x61 x61Var2 = this.w;
            String str2 = c2.business_intro.description;
            this.L = str2;
            x61Var2.setText(str2);
            document = c2.business_intro.sticker;
            this.y = document;
        } else {
            this.K = "";
            x61Var.setText("");
            x61 x61Var3 = this.w;
            this.L = "";
            x61Var3.setText("");
            document = null;
            this.I = null;
            this.y = null;
        }
        this.M = document == null ? 0L : document.id;
        this.x = document == null;
        u61 u61Var = this.n;
        if (u61Var != null) {
            u61Var.c(this.s.getText().toString(), this.w.getText().toString());
            u61 u61Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                c57 e0 = c57.e0(this.currentAccount);
                TLRPC.Document document3 = e0.C0;
                e0.q1();
                document2 = document3;
            }
            u61Var2.setSticker(document2);
        }
        if (this.x) {
            s61 s61Var = this.e;
            an.r(s61Var);
            an.i3(s61Var, 5000L);
        }
        za zaVar = this.a;
        if (zaVar != null && (kceVar = zaVar.j3) != null) {
            kceVar.O(true);
        }
        this.N = true;
    }

    public final void u0() {
        if (this.h.getParent() instanceof View) {
            int top = ((View) this.h.getParent()).getTop();
            float i = Utilities.i((top + r1) / (this.h.getMeasuredHeight() - an.M(36.0f)), 1.0f, 0.65f);
            this.n.setScaleX(i);
            this.n.setScaleY(i);
            this.n.setAlpha(Utilities.i(i * 2.0f, 1.0f, 0.0f));
            this.h.invalidate();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        u61 u61Var = this.n;
        if (u61Var != null && u61Var.isAttachedToWindow() && this.x) {
            u61 u61Var2 = this.n;
            c57 e0 = c57.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            s61 s61Var = new s61(this, (byte) 2);
            if (document == null) {
                u61Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = u61Var2.J;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            u61Var2.n.getImageReceiver().k1 = new sd2(u61Var2, s61Var);
            czb f = aw3.f(document, fqd.Wc, 1.0f, null);
            if (f != null) {
                u61Var2.n.q(mz5.b(document), ud2.a(document), f, document);
            } else {
                u61Var2.n.j(mz5.b(document), ud2.a(document), mz5.c(gk4.y(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            u61Var2.n.setOnClickListener(new oe1((Object) u61Var2, (Object) document, (byte) 18));
        }
    }
}
