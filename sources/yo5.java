// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yo5 extends e implements m28, b06 {
    public TLRPC.InputFile H;
    public TLRPC.InputFile I;
    public TLRPC.VideoSize J;
    public String K;
    public double L;
    public ArrayList M;
    public boolean N;
    public boolean O;
    public c06 P;
    public String Q;
    public final int R;
    public final boolean S;
    public qi9 T;
    public final boolean U;
    public String V;
    public final Location W;
    public int X;
    public int Y;
    public vh6 Z;
    public wo5 a;
    public xo5 a0;
    public pn9 b;
    public cl1 c;
    public ee0 d;
    public xa1 e;
    public al1 f;
    public AnimatorSet h;
    public bl1 n;
    public final je0 r;
    public FrameLayout s;
    public r3b w;
    public TLRPC.FileLocation x;
    public TLRPC.FileLocation y;

    public yo5(Bundle bundle) {
        super(bundle);
        this.R = bundle.getInt("chatType", 0);
        this.r = new je0((bqd) null);
        this.V = bundle.getString("address");
        this.W = (Location) bundle.getParcelable("location");
        this.U = bundle.getBoolean("forImport", false);
        this.Q = bundle.getString("title", null);
        this.S = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // b06
    public final boolean A() {
        return false;
    }

    @Override // b06
    public final void L(float f) {
        bl1 bl1Var = this.n;
        if (bl1Var == null) {
            return;
        }
        bl1Var.setProgress(f);
    }

    @Override // b06
    public final void U(boolean z, boolean z2) {
        bl1 bl1Var = this.n;
        if (bl1Var == null) {
            return;
        }
        bl1Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.B6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.h6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
        hashSet.add(Integer.valueOf(fqd.X5));
    }

    @Override // b06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new zk1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x02ba  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        cl1 cl1Var = this.c;
        if (cl1Var != null) {
            cl1Var.q();
        }
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(oo6.M0(2131747907, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 25));
        this.w = this.simpleActionBar.D(1, oo6.M0(2131751676, null), null, null);
        byte b = 3;
        z01 z01Var = new z01(this, context, b);
        this.fragmentView = z01Var;
        z01Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.fragmentView.setOnTouchListener(new p72((byte) 8));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        frameLayout.setLayoutParams(new co9(-1, -2));
        ee0 ee0Var = new ee0((byte) 5, context, this);
        this.d = ee0Var;
        int i = this.R;
        ee0Var.setRoundRadius(an.M(i == 5 ? 16.0f : 32.0f));
        je0 je0Var = this.r;
        je0Var.j(5L, null, null, null);
        this.d.setImageDrawable(je0Var);
        this.d.setContentDescription(oo6.M0(2131752046, null));
        FrameLayout frameLayout2 = this.s;
        ee0 ee0Var2 = this.d;
        boolean z = oo6.a0;
        frameLayout2.addView(ee0Var2, hyg.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 12.0f, z ? 16.0f : 0.0f, 12.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        xa1 xa1Var = new xa1((Object) this, context, (Object) paint, (byte) 9);
        this.e = xa1Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = oo6.a0;
        frameLayout3.addView(xa1Var, hyg.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 12.0f, z2 ? 16.0f : 0.0f, 12.0f));
        this.e.setOnClickListener(new s75(this, (byte) 11));
        this.T = new qi9(R.raw.camera, an.M(60.0f), an.M(60.0f), false, null);
        al1 al1Var = new al1(b, context, this);
        this.f = al1Var;
        al1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.T);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(an.M(0.0f), 0, 0, an.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        al1 al1Var2 = this.f;
        boolean z3 = oo6.a0;
        frameLayout4.addView(al1Var2, hyg.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 12.0f, z3 ? 15.0f : 0.0f, 12.0f));
        bl1 bl1Var = new bl1(this, context, r8);
        this.n = bl1Var;
        bl1Var.setSize(an.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        bl1 bl1Var2 = this.n;
        boolean z4 = oo6.a0;
        frameLayout5.addView(bl1Var2, hyg.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 12.0f, z4 ? 16.0f : 0.0f, 12.0f));
        m0(false, false);
        cl1 cl1Var2 = new cl1(context, z01Var, this, 0, false, null, (byte) 1);
        this.c = cl1Var2;
        cl1Var2.N = true;
        cl1Var2.setHint(oo6.M0((i == 0 || i == 4 || i == 5) ? 2131751045 : 2131751044, null));
        String str = this.Q;
        if (str != null) {
            this.c.setText(str);
            cl1 cl1Var3 = this.c;
            cl1Var3.setSelection(cl1Var3.getText().length());
            this.Q = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.M.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                lk4.g(e, true);
            }
            if (size == 2) {
                str2 = oo6.a0("GroupCreateMembersTwo", null, 2131749092, f.first_name, k0(0));
            } else if (size == 3) {
                str2 = oo6.a0("GroupCreateMembersThree", null, 2131749093, f.first_name, k0(0), k0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = oo6.a0("GroupCreateMembersFive", null, 2131749095, f.first_name, k0(0), k0(1), k0(2), k0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    cl1 cl1Var4 = this.c;
                    cl1Var4.A(0, cl1Var4.getText().length());
                }
            } else {
                str2 = oo6.a0("GroupCreateMembersFour", null, 2131749094, f.first_name, k0(0), k0(1), k0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        this.c.getEditText().addTextChangedListener(new d7(this, (byte) 28));
        this.w.a(this.c.a.length() > 0, false);
        FrameLayout frameLayout6 = this.s;
        cl1 cl1Var5 = this.c;
        boolean z5 = oo6.a0;
        frameLayout6.addView(cl1Var5, hyg.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        pn9 pn9Var = new pn9(context, null);
        this.b = pn9Var;
        pn9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.Z = new vh6(1, false);
        pn9 pn9Var2 = this.b;
        wo5 wo5Var = new wo5(this, context);
        this.a = wo5Var;
        pn9Var2.setAdapter(wo5Var);
        this.b.setLayoutManager(this.Z);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(oo6.a0 ? (byte) 1 : (byte) 2);
        z01Var.addView(this.b, 0, hyg.c(-1.0f, -1));
        this.b.setOnScrollListener(new ss2(this, (byte) 21));
        this.b.setOnItemClickListener(new uo5(this));
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = wp7.A5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof bp5) {
                        ((bp5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == q28.U) {
            this.X = 0;
            this.O = false;
            r3b r3bVar = this.w;
            if (r3bVar != null) {
                r3bVar.b(false);
            }
            cl1 cl1Var = this.c;
            if (cl1Var != null) {
                cl1Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == q28.T) {
            this.X = 0;
            long longValue = ((Long) objArr[0]).longValue();
            xo5 xo5Var = this.a0;
            if (xo5Var != null) {
                xo5Var.a(this, longValue);
            } else {
                q28.f(this.currentAccount).k(q28.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new qx1(bundle), true);
            }
            if (this.H == null && this.I == null && this.J == null) {
                return;
            }
            getMessagesController().z(longValue, null, this.H, this.I, this.J, this.L, this.K, this.x, this.y, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        if (this.P.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return dialog != this.P.c && super.dismissDialogOnPause(dialog);
    }

    @Override // b06
    public final boolean g() {
        return true;
    }

    @Override // b06
    public final zs8 getCloseIntoObject() {
        return null;
    }

    @Override // b06
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.f7));
        arrayList.add(new jrd(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.g7));
        arrayList.add(new jrd(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.h7));
        arrayList.add(new jrd(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Gi));
        arrayList.add(new jrd(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.Hi));
        arrayList.add(new jrd(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.e6));
        arrayList.add(new jrd(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.f6));
        arrayList.add(new jrd(this.b, 4, new Class[]{bp5.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.Ji));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final String k0(int i) {
        return getMessagesController().b2((Long) this.M.get(i)).first_name;
    }

    public final /* synthetic */ void l0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(ms7.b0(this.currentAccount).l0(arrayList2));
        countDownLatch.countDown();
    }

    public final void m0(boolean z, boolean z2) {
        if (this.f == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (!z2) {
            al1 al1Var = this.f;
            if (z) {
                al1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            al1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            al1 al1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(al1Var2, (Property<al1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<bl1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            al1 al1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(al1Var3, (Property<al1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<bl1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new op4((byte) 5, this, z));
        this.h.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.P.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        cl1 cl1Var = this.c;
        if (cl1Var == null || !cl1Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        cl1Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yo5 yo5Var;
        q28.f(this.currentAccount).b(this, 2);
        q28.f(this.currentAccount).b(this, q28.T);
        q28.f(this.currentAccount).b(this, q28.U);
        c06 c06Var = new c06(2, true, true);
        this.P = c06Var;
        c06Var.a = this;
        c06Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.M = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = vsf.f(i, 1, longArray[i], this.M);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.M.size(); i2++) {
            Long l = (Long) this.M.get(i2);
            if (getMessagesController().b2(l) == null) {
                arrayList.add(l);
            }
        }
        if (arrayList.isEmpty()) {
            yo5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            yo5Var = this;
            ms7.b0(this.currentAccount).a.b(new mi5((Object) yo5Var, (Object) arrayList2, (Object) arrayList, (Object) countDownLatch, (byte) 3));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                lk4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                yo5Var.getMessagesController().p4((TLRPC.User) obj, true, false);
            }
        }
        yo5Var.Y = yo5Var.getUserConfig().t0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q28.f(this.currentAccount).n(this, 2);
        q28.f(this.currentAccount).n(this, q28.T);
        q28.f(this.currentAccount).n(this, q28.U);
        this.P.c();
        if (this.X != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
        }
        cl1 cl1Var = this.c;
        if (cl1Var != null) {
            cl1Var.q();
        }
        an.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        cl1 cl1Var = this.c;
        if (cl1Var != null) {
            cl1Var.u();
        }
        this.P.i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.P.j(i, strArr, iArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        cl1 cl1Var = this.c;
        if (cl1Var != null) {
            cl1Var.v();
        }
        wo5 wo5Var = this.a;
        if (wo5Var != null) {
            wo5Var.f();
        }
        this.P.k();
        an.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        try {
            pn9 pn9Var = this.b;
            if (pn9Var != null) {
                pn9Var.F1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            cl1 cl1Var = this.c;
            if (cl1Var == null || cl1Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(fqd.A6));
            this.c.getEditText().v(getThemedColor(fqd.e6), getThemedColor(fqd.f6), getThemedColor(fqd.j7));
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            cl1 cl1Var = this.c;
            u04 u04Var = cl1Var.a;
            u04Var.requestFocus();
            z04 z04Var = cl1Var.T;
            if (z04Var != null) {
                ((s42) ((xef) z04Var).b).v(u04Var);
            } else {
                an.J3(u04Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        c06 c06Var = this.P;
        if (c06Var != null) {
            c06Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            cl1 cl1Var = this.c;
            if (cl1Var != null) {
                cl1Var.setText(string);
            } else {
                this.Q = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        c06 c06Var = this.P;
        if (c06Var != null && (str = c06Var.f) != null) {
            bundle.putString("path", str);
        }
        cl1 cl1Var = this.c;
        if (cl1Var != null) {
            String obj = cl1Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // b06
    public final void a0() {
    }
}
