// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class w32 extends x12 implements xsb, kr7, y94 {
    public final qm0 J;
    public final FrameLayout K;
    public final eu L;
    public final l32 M;
    public final HashMap N;
    public final ArrayList O;
    public boolean P;
    public final q32 Q;
    public final s32 R;
    public final j44 S;
    public final h22 T;
    public final b22 U;
    public n32 V;
    public boolean W;

    public w32(j22 j22Var, atb atbVar, Context context) {
        super(j22Var, atbVar, context);
        this.J = new qm0(0, this, q53.h, 380L, false);
        this.N = new HashMap();
        this.O = new ArrayList();
        this.P = false;
        this.R = new s32(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        b22 b22Var = new b22(this.d, atbVar, context);
        this.U = b22Var;
        h22 h22Var = new h22(context, this.d, new fe1((Object) b22Var, (byte) 20));
        this.T = h22Var;
        b22Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        String M0 = ue6.M0(2131745482, null);
        l7 l7Var = b22Var.r;
        l7Var.setHint(M0);
        byte b = 8;
        l7Var.addTextChangedListener(new b7(this, b));
        frameLayout.addView(h22Var, vxe.g());
        FrameLayout.LayoutParams d = vxe.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(b22Var, d);
        j44 j44Var = new j44(context, atbVar);
        this.S = j44Var;
        j44Var.c();
        j44Var.setText(ue6.M0(2131747941, null));
        addView(j44Var, vxe.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        eu euVar = new eu(this, context, atbVar, b);
        this.L = euVar;
        setBlur3Capture(euVar);
        this.r = true;
        this.n = true;
        euVar.x1();
        euVar.setClipToPadding(false);
        getContext();
        l32 l32Var = new l32(this, gl.M(9.0f), euVar, (byte) 0);
        this.M = l32Var;
        euVar.setLayoutManager(l32Var);
        l32Var.P = false;
        euVar.setHorizontalScrollBarEnabled(false);
        euVar.setVerticalScrollBarEnabled(false);
        euVar.setClipToPadding(false);
        addView(euVar, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        q32 q32Var = new q32(this, context);
        this.Q = q32Var;
        euVar.setAdapter(q32Var);
        cub.l(euVar, 21, etb.A5, atbVar);
        euVar.setOnItemClickListener(new l0(this, atbVar, (byte) 9));
        euVar.setOnScrollListener(new y(this, (byte) 19));
        euVar.setOnItemLongClickListener(new i32(this));
        FrameLayout.LayoutParams e = vxe.e(-1, 60, 51);
        ((ViewGroup.MarginLayoutParams) e).height += this.d.T.c;
        addView(frameLayout, e);
        or7.f(this.d.N2).b(this, or7.N);
        f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentTop() {
        eu euVar = this.L;
        if (euVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = euVar.getChildAt(0);
        eb9 eb9Var = (eb9) euVar.H(childAt);
        if (eb9Var == null) {
            return -1000;
        }
        int paddingTop = euVar.getPaddingTop();
        if (eb9Var.b() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    @Override // x12
    public final void N(int i, int i2) {
        int i3;
        j22 j22Var = this.d;
        if (j22Var.y2.Q() > gl.M(20.0f)) {
            i3 = gl.M(8.0f);
            j22Var.J = false;
        } else {
            i3 = j22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            j22Var.J = true;
        }
        this.L.w1(0, i3 + j22Var.T.c, 0, this.f);
    }

    @Override // x12
    public final void T(x12 x12Var) {
        this.M.g1(0, 0);
    }

    @Override // x12
    public final void V() {
        this.L.C0(0);
    }

    @Override // x12
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        HashMap hashMap = this.N;
        int i3 = 0;
        if ((hashMap.size() == 0 && this.V == null) || this.P) {
            return false;
        }
        this.P = true;
        final ArrayList arrayList = new ArrayList(hashMap.size());
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            arrayList.add(e0(hashMap.get((m32) obj)));
        }
        j22 j22Var = this.d;
        return ij.Y(j22Var.N2, j22Var.k0(), j22Var.f0() + arrayList.size(), new vhc() { // from class: j32
            @Override // vhc
            public final void a(Object obj2) {
                w32 w32Var = w32.this;
                n32 n32Var = w32Var.V;
                j22 j22Var2 = w32Var.d;
                String obj3 = j22Var2.j0().getText().toString();
                ((Long) obj2).getClass();
                n32Var.a(arrayList, obj3, z, i, j, z2);
                j22Var2.dismiss();
            }
        }, 0L);
    }

    @Override // x12
    public final boolean Z() {
        return false;
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.q5));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
    }

    public final void d0(v32 v32Var, Object obj) {
        boolean z;
        HashMap hashMap = this.N;
        if (hashMap.isEmpty() && !this.W) {
            String a0 = ue6.a0("AttachContactsSlowMode", null, 2131753963, new Object[0]);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
            String M0 = ue6.M0(R.string.AppName, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = a0;
            m00.u(null, 2131747545, alertDialog$Builder, null);
            return;
        }
        m32 a = m32.a(obj);
        boolean containsKey = hashMap.containsKey(a);
        ArrayList arrayList = this.O;
        if (containsKey) {
            hashMap.remove(a);
            arrayList.remove(a);
            z = false;
        } else {
            hashMap.put(a, obj);
            arrayList.add(a);
            z = true;
        }
        qh2 qh2Var = v32Var.d;
        if (qh2Var.getVisibility() != 0) {
            qh2Var.setVisibility(0);
        }
        qh2Var.a(z, true);
        this.d.m1(z ? 1 : 2);
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        q32 q32Var;
        if (i != or7.N || (q32Var = this.Q) == null) {
            return;
        }
        q32Var.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TLRPC.TL_userContact_old2 e0(Object obj) {
        String str;
        mw2 mw2Var;
        String str2;
        ArrayList arrayList;
        ArrayList<TLRPC.RestrictionReason> arrayList2;
        int lastIndexOf;
        if (obj instanceof mw2) {
            mw2Var = (mw2) obj;
            TLRPC.User user = mw2Var.m;
            if (user != null) {
                str = user.first_name;
                str2 = user.last_name;
            } else {
                str = mw2Var.i;
                str2 = mw2Var.j;
            }
        } else {
            TLRPC.User user2 = (TLRPC.User) obj;
            mw2 mw2Var2 = new mw2();
            str = user2.first_name;
            mw2Var2.i = str;
            String str3 = user2.last_name;
            mw2Var2.j = str3;
            mw2Var2.e.add(user2.phone);
            mw2Var2.m = user2;
            mw2Var = mw2Var2;
            str2 = str3;
        }
        String m = pw2.m(0, str, str2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String str4 = mw2Var.b;
        if (str4 != null) {
            arrayList = gl.d2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str4), this.d.N2, true, arrayList3, m);
        } else {
            fl flVar = new fl();
            flVar.c = 0;
            String str5 = "TEL;MOBILE:+" + mw2Var.m.phone;
            flVar.b = str5;
            flVar.a.add(str5);
            arrayList4.add(flVar);
            arrayList = null;
        }
        TLRPC.User user3 = mw2Var.m;
        if (arrayList != null) {
            for (int i = 0; i < arrayList3.size(); i++) {
                fl flVar2 = (fl) arrayList3.get(i);
                if (flVar2.c == 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList4.size()) {
                            arrayList4.add(flVar2);
                            break;
                        }
                        if (((fl) arrayList4.get(i2)).c(false).equals(flVar2.c(false))) {
                            flVar2.d = false;
                            break;
                        }
                        i2++;
                    }
                } else {
                    arrayList5.add(flVar2);
                }
            }
            if (!arrayList.isEmpty()) {
                TLRPC.User user4 = (TLRPC.User) arrayList.get(0);
                arrayList2 = user4.restriction_reason;
                if (TextUtils.isEmpty(str)) {
                    str = user4.first_name;
                    str2 = user4.last_name;
                }
                TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                if (user3 == null) {
                    tL_userContact_old2.id = user3.id;
                    tL_userContact_old2.access_hash = user3.access_hash;
                    tL_userContact_old2.photo = user3.photo;
                    tL_userContact_old2.status = user3.status;
                    tL_userContact_old2.first_name = user3.first_name;
                    tL_userContact_old2.last_name = user3.last_name;
                    tL_userContact_old2.phone = user3.phone;
                    if (arrayList2 != null) {
                        tL_userContact_old2.restriction_reason = arrayList2;
                    }
                } else {
                    tL_userContact_old2.first_name = str;
                    tL_userContact_old2.last_name = str2;
                }
                StringBuilder sb = tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", pw2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                lastIndexOf = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf >= 0) {
                    tL_userContact_old2.phone = null;
                    for (int size = arrayList4.size() - 1; size >= 0; size--) {
                        fl flVar3 = (fl) arrayList4.get(size);
                        boolean z = flVar3.d;
                        ArrayList arrayList6 = flVar3.a;
                        if (z) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = flVar3.c(false);
                            }
                            for (int i3 = 0; i3 < arrayList6.size(); i3++) {
                                sb.insert(lastIndexOf, ((String) arrayList6.get(i3)) + "\n");
                            }
                        }
                    }
                    for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                        fl flVar4 = (fl) arrayList5.get(size2);
                        boolean z2 = flVar4.d;
                        ArrayList arrayList7 = flVar4.a;
                        if (z2) {
                            for (int size3 = arrayList7.size() - 1; size3 >= 0; size3 += -1) {
                                sb.insert(lastIndexOf, ((String) arrayList7.get(size3)) + "\n");
                            }
                        }
                    }
                    tL_userContact_old2.restriction_reason.clear();
                    TLRPC.RestrictionReason restrictionReason = new TLRPC.RestrictionReason();
                    restrictionReason.text = sb.toString();
                    restrictionReason.reason = "";
                    restrictionReason.platform = "";
                    tL_userContact_old2.restriction_reason.add(restrictionReason);
                }
                return tL_userContact_old2;
            }
        }
        arrayList2 = null;
        TLRPC.TL_userContact_old2 tL_userContact_old22 = new TLRPC.TL_userContact_old2();
        if (user3 == null) {
        }
        if (tL_userContact_old22.restriction_reason.isEmpty()) {
        }
        lastIndexOf = sb.lastIndexOf("END:VCARD");
        if (lastIndexOf >= 0) {
        }
        return tL_userContact_old22;
    }

    public final void f0() {
        this.S.setVisibility(this.L.getAdapter().b() == 2 ? 0 : 8);
        g0();
    }

    public final void g0() {
        View childAt;
        j44 j44Var = this.S;
        if (j44Var.getVisibility() != 0 || (childAt = this.L.getChildAt(0)) == null) {
            return;
        }
        j44Var.setTranslationY((childAt.getTop() + (j44Var.getMeasuredHeight() - getMeasuredHeight())) / 2);
    }

    @Override // x12
    public int getCurrentItemTop() {
        eu euVar = this.L;
        if (euVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = euVar.getChildAt(0);
        eb9 eb9Var = (eb9) euVar.H(childAt);
        int top = (childAt.getTop() - this.d.T.c) - gl.M(8.0f);
        int i = (top <= 0 || eb9Var == null || eb9Var.b() != 0) ? 0 : top;
        qm0 qm0Var = this.J;
        if (top < 0 || eb9Var == null || eb9Var.b() != 0) {
            qm0Var.a(true, true);
            top = i;
        } else {
            qm0Var.a(false, true);
        }
        this.K.setTranslationY(top);
        return gl.M(12.0f) + top;
    }

    @Override // x12
    public int getFirstOffset() {
        return gl.M(4.0f) + getListTopPadding();
    }

    @Override // x12
    public int getListTopPadding() {
        return this.L.getPaddingTop();
    }

    public ArrayList<TLRPC.User> getSelected() {
        HashMap hashMap = this.N;
        ArrayList<TLRPC.User> arrayList = new ArrayList<>(hashMap.size());
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(e0(hashMap.get((m32) obj)));
        }
        return arrayList;
    }

    @Override // x12
    public int getSelectedItemsCount() {
        return this.N.size();
    }

    @Override // x12
    public ArrayList<eub> getThemeDescriptions() {
        ArrayList<eub> arrayList = new ArrayList<>();
        arrayList.add(new eub(this.S, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.c7));
        arrayList.add(new eub(this.S, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h6));
        int i = etb.q5;
        arrayList.add(new eub(this.L, 0, new Class[]{v32.class}, new String[]{"nameTextView"}, (Drawable[]) null, (dub) null, i));
        return arrayList;
    }

    @Override // x12
    public final void j(ArrayList arrayList) {
        arrayList.add(this.S);
        super.j(arrayList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g0();
    }

    @Override // x12
    public final boolean r() {
        return this.U.h();
    }

    public void setDelegate(n32 n32Var) {
        this.V = n32Var;
    }

    public void setMultipleSelectionAllowed(boolean z) {
        this.W = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(wl0 wl0Var) {
        b22 b22Var = this.U;
        if (b22Var != null) {
            b22Var.setupBlurredBackground(wl0Var.c(b22Var, izd.a(this.c), false));
        }
    }

    @Override // xsb
    public final void updateColors() {
        try {
            b22 b22Var = this.U;
            if (b22Var != null) {
                b22Var.updateColors();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            this.T.setFadeAlpha(f);
        }
    }

    @Override // x12
    public final void w() {
        or7.f(this.d.N2).n(this, or7.N);
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
