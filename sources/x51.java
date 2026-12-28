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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x51 extends q4f implements uv7 {
    public String H;
    public h3c I;
    public boolean J;
    public String K;
    public String L;
    public long M;
    public boolean N;
    public boolean O;
    public w51 P;
    public pta f;
    public t51 h;
    public s51 n;
    public o2a r;
    public v51 s;
    public v51 w;
    public TLRPC.Document y;
    public final q51 e = new q51(this, 1);
    public boolean x = true;

    public x51() {
        sy6 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.C0;
        mediaDataController.q1();
        this.y = document;
        this.O = q0();
    }

    @Override // q4f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        nm.a3(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new s51(context, this.currentAccount, this.y, getResourceProvider());
        t51 t51Var = new t51(this, context);
        this.h = t51Var;
        t51Var.setWillNotDraw(false);
        this.r = aje.f0(nm.M(16.0f), this.n, this.h, getResourceProvider());
        u51 u51Var = new u51(context, (byte) 0);
        u51Var.setScaleType(ImageView.ScaleType.MATRIX);
        u51Var.setImageDrawable(av8.d(null, this.currentAccount, getUserConfig().e(), aje.I.o()));
        this.h.addView(u51Var, nqh.e(-1, -1, yv7.D1));
        this.h.addView(this.n, nqh.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        v51 v51Var = new v51(this, context, ki6.M0(2131752661, null), getMessagesController().r4.A2.f(), this.resourceProvider, (byte) 0);
        this.s = v51Var;
        v51Var.r = true;
        v51Var.setShowLimitOnFocus(true);
        v51 v51Var2 = this.s;
        int i = aje.X5;
        cke.h(i, getResourceProvider(), v51Var2);
        this.s.setDivider(true);
        v51 v51Var3 = this.s;
        v51Var3.getClass();
        v51Var3.d(new x82(v51Var3, b));
        v51 v51Var4 = new v51(this, context, ki6.M0(2131752665, null), getMessagesController().r4.B2.f(), this.resourceProvider, (byte) 1);
        this.w = v51Var4;
        v51Var4.setShowLimitOnFocus(true);
        cke.h(i, getResourceProvider(), this.w);
        this.w.setDivider(true);
        v51 v51Var5 = this.w;
        v51Var5.getClass();
        v51Var5.d(new x82(v51Var5, b));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.j3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 13));
        this.f = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        o0(false);
        this.a.addOnLayoutChangeListener(new zx0(this, b));
        this.a.l(new x(this, (byte) 11));
        xa xaVar = this.a;
        xaVar.l3 = true;
        xaVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        t0();
        new n46(this.fragmentView, false, new mg2(this, (byte) 9));
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.G0) {
            t0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // q4f
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        arrayList.add(d3f.k(this.h));
        arrayList.add(d3f.v(ki6.M0(2131752667, null)));
        arrayList.add(d3f.k(this.s));
        arrayList.add(d3f.k(this.w));
        if (this.x) {
            arrayList.add(d3f.f(ki6.M0(2131752663, null), ki6.M0(2131752662, null), 1));
        } else if (this.H != null) {
            String M0 = ki6.M0(2131752663, null);
            String str = this.H;
            d3f d3fVar = new d3f(3);
            d3fVar.d = 1;
            d3fVar.m = M0;
            d3fVar.H = str;
            arrayList.add(d3fVar);
        } else {
            String M02 = ki6.M0(2131752663, null);
            TLRPC.Document document = this.y;
            d3f d3fVar2 = new d3f(3);
            d3fVar2.d = 1;
            d3fVar2.m = M02;
            d3fVar2.H = document;
            arrayList.add(d3fVar2);
        }
        arrayList.add(d3f.E(ki6.M0(2131752666, null)));
        boolean q0 = q0();
        this.O = !q0;
        if (!q0) {
            arrayList.add(d3f.E(null));
            d3f e = d3f.e(2, ki6.M0(2131752664, null));
            e.s = true;
            arrayList.add(e);
        }
        d3f d3fVar3 = new d3f(8);
        d3fVar3.m = null;
        arrayList.add(d3fVar3);
    }

    @Override // q4f
    public final CharSequence i0() {
        return ki6.M0(2131752668, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q4f
    public final void j0(d3f d3fVar, View view) {
        int i = d3fVar.d;
        byte b = 1;
        if (i == 1) {
            v04 v04Var = new v04(getResourceProvider(), getParentActivity(), true, true);
            v04Var.x1 = new y11(this, view, b);
            v04Var.y1 = new q51(this, 0 == true ? 1 : 0);
            for (View view2 : v04Var.o1.getViewPages()) {
                if (view2 instanceof k04) {
                    j04 j04Var = ((k04) view2).c;
                    if (j04Var.L == null) {
                        j04Var.D(null);
                    }
                }
            }
            showDialog(v04Var);
            return;
        }
        if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            nm.x1(this.s.d);
            nm.x1(this.w.d);
            this.x = true;
            this.n.c("", "");
            s51 s51Var = this.n;
            sy6 e0 = sy6.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            this.y = document;
            s51Var.setSticker(document);
            q51 q51Var = this.e;
            nm.r(q51Var);
            nm.i3(q51Var, 5000L);
            o0(true);
        }
    }

    public final void o0(boolean z) {
        if (this.f != null) {
            this.f.a(p0(), z);
            xa xaVar = this.a;
            if (xaVar == null || xaVar.j3 == null || this.O == (!q0())) {
                return;
            }
            xa xaVar2 = this.a;
            if (xaVar2 != null && xaVar2.getChildCount() > 0) {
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
                    if (this.c == 0 && top > nm.M(88.0f)) {
                        this.d = nm.M(88.0f);
                    }
                    this.a.i3.g1(i2, view.getTop() - this.a.getPaddingTop());
                }
            }
            this.a.j3.O(true);
            int i4 = this.c;
            if (i4 >= 0) {
                xa xaVar3 = this.a;
                xaVar3.i3.g1(i4, this.d - xaVar3.getPaddingTop());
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
            String M0 = ki6.M0(2131743284, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131752660, null);
            alertDialog$Builder.j(ki6.M0(2131754169, null), new re(this) { // from class: r51
                public final /* synthetic */ x51 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i) {
                    byte b2 = b;
                    x51 x51Var = this.b;
                    switch (b2) {
                        case 0:
                            x51Var.s0();
                            break;
                        default:
                            x51Var.finishFragment();
                            break;
                    }
                }
            });
            final byte b2 = 1;
            alertDialog$Builder.g(ki6.M0(2131747145, null), new re(this) { // from class: r51
                public final /* synthetic */ x51 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i) {
                    byte b22 = b2;
                    x51 x51Var = this.b;
                    switch (b22) {
                        case 0:
                            x51Var.s0();
                            break;
                        default:
                            x51Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(zeVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yv7.G0);
        sy6.e0(this.currentAccount).E(0);
        sy6.e0(this.currentAccount).Z0(false, true, false, 0);
        sy6.e0(this.currentAccount).Z0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.G0);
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
        v51 v51Var = this.s;
        if (v51Var == null || this.w == null) {
            return true;
        }
        return TextUtils.isEmpty(v51Var.getText()) && TextUtils.isEmpty(this.w.getText()) && this.x;
    }

    public final void r0() {
        x51 x51Var;
        my2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() == null || getParentActivity() == null || this.P != null) {
            x51Var = this;
        } else {
            x51Var = this;
            w51 w51Var = new w51(x51Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            x51Var.P = w51Var;
            w51Var.g3 = new i75((Object) x51Var, (byte) 15);
        }
        x51Var.P.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        x51Var.P.X0(1, false);
        w51 w51Var2 = x51Var.P;
        w51Var2.b3 = true;
        w51Var2.b0(new d(x51Var, (byte) 20));
        x51Var.P.v0();
        w51 w51Var3 = x51Var.P;
        w51Var3.C0 = null;
        if (x51Var.visibleDialog != null) {
            w51Var3.show();
        } else {
            x51Var.showDialog(w51Var3);
        }
    }

    public final void s0() {
        TLRPC.Document document;
        pta ptaVar = this.f;
        if (ptaVar.y.f) {
            return;
        }
        ptaVar.b(true);
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        bnd bndVar = new bnd();
        byte b = 0;
        i3c i3cVar = null;
        if (!q0()) {
            f2c f2cVar = new f2c();
            bndVar.intro = f2cVar;
            f2cVar.title = this.s.getText().toString();
            bndVar.intro.description = this.w.getText().toString();
            if (!this.x && (this.y != null || this.I != null)) {
                f2c f2cVar2 = bndVar.intro;
                f2cVar2.flags |= 1;
                h3c h3cVar = this.I;
                if (h3cVar != null) {
                    f2cVar2.sticker = h3cVar;
                } else {
                    gj7 messagesController = getMessagesController();
                    TLRPC.Document document2 = this.y;
                    messagesController.getClass();
                    if (document2 != null) {
                        i3cVar = new i3c(b);
                        i3cVar.id = document2.id;
                        i3cVar.access_hash = document2.access_hash;
                        byte[] bArr = document2.file_reference;
                        i3cVar.file_reference = bArr;
                        if (bArr == null) {
                            i3cVar.file_reference = new byte[0];
                        }
                    }
                    f2cVar2.sticker = i3cVar;
                }
            }
            if (c2 != null) {
                c2.flags2 |= 16;
                yrb yrbVar = new yrb();
                c2.business_intro = yrbVar;
                f2c f2cVar3 = bndVar.intro;
                yrbVar.title = f2cVar3.title;
                yrbVar.description = f2cVar3.description;
                if (!this.x && (document = this.y) != null) {
                    yrbVar.flags |= 1;
                    yrbVar.sticker = document;
                }
            }
        } else if (c2 != null) {
            c2.flags2 &= -17;
            c2.business_intro = null;
        }
        getConnectionsManager().sendRequest(bndVar, new fg(this, (byte) 9));
        getMessagesStorage().q2(c2, false);
    }

    public final void t0() {
        TLRPC.Document document;
        o4f o4fVar;
        if (this.N) {
            return;
        }
        rzc c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        yrb yrbVar = c2.business_intro;
        v51 v51Var = this.s;
        if (yrbVar != null) {
            String str = yrbVar.title;
            this.K = str;
            v51Var.setText(str);
            v51 v51Var2 = this.w;
            String str2 = c2.business_intro.description;
            this.L = str2;
            v51Var2.setText(str2);
            document = c2.business_intro.sticker;
            this.y = document;
        } else {
            this.K = "";
            v51Var.setText("");
            v51 v51Var3 = this.w;
            this.L = "";
            v51Var3.setText("");
            document = null;
            this.I = null;
            this.y = null;
        }
        this.M = document == null ? 0L : document.id;
        this.x = document == null;
        s51 s51Var = this.n;
        if (s51Var != null) {
            s51Var.c(this.s.getText().toString(), this.w.getText().toString());
            s51 s51Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                sy6 e0 = sy6.e0(this.currentAccount);
                TLRPC.Document document3 = e0.C0;
                e0.q1();
                document2 = document3;
            }
            s51Var2.setSticker(document2);
        }
        if (this.x) {
            q51 q51Var = this.e;
            nm.r(q51Var);
            nm.i3(q51Var, 5000L);
        }
        xa xaVar = this.a;
        if (xaVar != null && (o4fVar = xaVar.j3) != null) {
            o4fVar.O(true);
        }
        this.N = true;
    }

    public final void u0() {
        if (this.h.getParent() instanceof View) {
            int top = ((View) this.h.getParent()).getTop();
            float i = Utilities.i((top + r1) / (this.h.getMeasuredHeight() - nm.M(36.0f)), 1.0f, 0.65f);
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
        s51 s51Var = this.n;
        if (s51Var != null && s51Var.isAttachedToWindow() && this.x) {
            s51 s51Var2 = this.n;
            sy6 e0 = sy6.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            q51 q51Var = new q51(this, (byte) 2);
            if (document == null) {
                s51Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = s51Var2.J;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            s51Var2.n.getImageReceiver().k1 = new qb2(s51Var2, q51Var);
            lob f = at3.f(document, aje.Wc, 1.0f, null);
            if (f != null) {
                s51Var2.n.q(yt5.b(document), sb2.a(document), f, document);
            } else {
                s51Var2.n.i(yt5.b(document), sb2.a(document), yt5.c(og4.y(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            s51Var2.n.setOnClickListener(new gd1((Object) s51Var2, (Object) document, (byte) 18));
        }
    }
}
