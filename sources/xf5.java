// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.location.Location;
import android.os.Bundle;
import android.os.Vibrator;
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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class xf5 extends e implements kr7, xq5 {
    public TLRPC.FileLocation E;
    public TLRPC.FileLocation F;
    public TLRPC.InputFile G;
    public TLRPC.InputFile H;
    public TLRPC.VideoSize I;
    public String J;
    public double K;
    public ArrayList L;
    public boolean M;
    public boolean N;
    public yq5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public t69 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public qf4 Y;
    public wf5 Z;
    public vf5 a;
    public ub9 b;
    public tv3 c;
    public wb0 d;
    public m81 e;
    public ri1 f;
    public AnimatorSet h;
    public si1 n;
    public final bc0 r;
    public FrameLayout s;
    public xr4 w;
    public m8 x;
    public Drawable y;

    public xf5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new bc0((atb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // xq5
    public final void I(float f) {
        si1 si1Var = this.n;
        if (si1Var == null) {
            return;
        }
        si1Var.setProgress(f);
    }

    @Override // xq5
    public final void P(boolean z, boolean z2) {
        si1 si1Var = this.n;
        if (si1Var == null) {
            return;
        }
        si1Var.setProgress(0.0f);
    }

    @Override // xq5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new mi1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.H6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.n6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    public final String c0(int i) {
        return getMessagesController().X1((Long) this.L.get(i)).first_name;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0316  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        tv3 tv3Var = this.c;
        if (tv3Var != null) {
            tv3Var.q();
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ue6.M0(2131748016, null));
        a aVar = this.actionBar;
        int i = etb.a7;
        cub.h(i, getResourceProvider(), aVar);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 24));
        byte b3 = 3;
        uy0 uy0Var = new uy0(this, context, b3);
        cub.h(i, getResourceProvider(), uy0Var);
        this.fragmentView = uy0Var;
        uy0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        byte b4 = 10;
        this.fragmentView.setOnTouchListener(new q02((byte) 10));
        this.y = context.getResources().getDrawable(R.drawable.greydivider_top).mutate();
        stb stbVar = new stb((byte) 8, context, this);
        stbVar.setOrientation(1);
        uy0Var.addView(stbVar, vxe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        int M = gl.M(16.0f);
        int i2 = etb.d6;
        InsetDrawable d0 = etb.d0(M, getThemedColor(i2));
        ytb M2 = cub.M(i2);
        atb resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        cub.j(frameLayout, d0, M2, null, resourceProvider);
        stbVar.addView(this.s, vxe.k(9.0f, 0.0f, 9.0f, 0.0f, -1, -2));
        wb0 wb0Var = new wb0((byte) 5, context, this);
        this.d = wb0Var;
        int i3 = this.Q;
        wb0Var.setRoundRadius(gl.M(i3 == 5 ? 16.0f : 32.0f));
        bc0 bc0Var = this.r;
        bc0Var.j(5L, null, null, null);
        this.d.setImageDrawable(bc0Var);
        this.d.setContentDescription(ue6.M0(2131752080, null));
        FrameLayout frameLayout2 = this.s;
        wb0 wb0Var2 = this.d;
        boolean z = ue6.a0;
        frameLayout2.addView(wb0Var2, vxe.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 16.0f, z ? 16.0f : 0.0f, 16.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        m81 m81Var = new m81(this, context, paint, b4);
        this.e = m81Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = ue6.a0;
        frameLayout3.addView(m81Var, vxe.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 16.0f, z2 ? 16.0f : 0.0f, 16.0f));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: sf5
            public final /* synthetic */ xf5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b2) {
                    case 0:
                        xf5 xf5Var = this.b;
                        xf5Var.O.n(xf5Var.E != null, new tb5(xf5Var, (byte) 8), new o1(xf5Var, (byte) 24), 0);
                        xf5Var.S.H(0);
                        xf5Var.S.K(43);
                        xf5Var.f.d();
                        break;
                    default:
                        xf5 xf5Var2 = this.b;
                        if (!xf5Var2.N) {
                            if (xf5Var2.c.a.length() != 0) {
                                xf5Var2.N = true;
                                gl.u1(xf5Var2.c);
                                xf5Var2.c.setEnabled(false);
                                if (!xf5Var2.O.g()) {
                                    xr4 xr4Var = xf5Var2.w;
                                    if (xr4Var != null) {
                                        xr4Var.f(true, true);
                                    }
                                    xf5Var2.W = xf5Var2.getMessagesController().S(xf5Var2.c.getText().toString(), xf5Var2.L, null, xf5Var2.Q, xf5Var2.T, xf5Var2.V, xf5Var2.U, xf5Var2.X, xf5Var2);
                                    break;
                                } else {
                                    xf5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) xf5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                gl.A3(xf5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.S = new t69(R.raw.camera, gl.M(60.0f), gl.M(60.0f), false, null);
        ri1 ri1Var = new ri1(b3, context, this);
        this.f = ri1Var;
        ri1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.S);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(gl.M(0.0f), 0, 0, gl.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        ri1 ri1Var2 = this.f;
        boolean z3 = ue6.a0;
        frameLayout4.addView(ri1Var2, vxe.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 16.0f, z3 ? 15.0f : 0.0f, 16.0f));
        si1 si1Var = new si1(this, context, b);
        this.n = si1Var;
        si1Var.setSize(gl.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        si1 si1Var2 = this.n;
        boolean z4 = ue6.a0;
        frameLayout5.addView(si1Var2, vxe.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 16.0f, z4 ? 16.0f : 0.0f, 16.0f));
        e0(false, false);
        tv3 tv3Var2 = new tv3(context, uy0Var, this, 0, false, null);
        this.c = tv3Var2;
        tv3Var2.setHint(ue6.M0((i3 == 0 || i3 == 4 || i3 == 5) ? 2131751079 : 2131751078, null));
        String str = this.P;
        if (str != null) {
            this.c.setText(str);
            tv3 tv3Var3 = this.c;
            tv3Var3.setSelection(tv3Var3.getText().length());
            this.P = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.L.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                zd4.g(e, true);
            }
            if (size == 2) {
                str2 = ue6.a0("GroupCreateMembersTwo", null, 2131749196, f.first_name, c0(0));
            } else if (size == 3) {
                str2 = ue6.a0("GroupCreateMembersThree", null, 2131749197, f.first_name, c0(0), c0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = ue6.a0("GroupCreateMembersFive", null, 2131749199, f.first_name, c0(0), c0(1), c0(2), c0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    tv3 tv3Var4 = this.c;
                    tv3Var4.A(0, tv3Var4.getText().length());
                }
            } else {
                str2 = ue6.a0("GroupCreateMembersFour", null, 2131749198, f.first_name, c0(0), c0(1), c0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        FrameLayout frameLayout6 = this.s;
        tv3 tv3Var5 = this.c;
        boolean z5 = ue6.a0;
        frameLayout6.addView(tv3Var5, vxe.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        ub9 ub9Var = new ub9(context, null);
        this.b = ub9Var;
        ub9Var.x1();
        this.Y = new qf4(1, this.b);
        ub9 ub9Var2 = this.b;
        vf5 vf5Var = new vf5(this, context);
        this.a = vf5Var;
        ub9Var2.setAdapter(vf5Var);
        this.b.setLayoutManager(this.Y);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(ue6.a0 ? 1 : 2);
        stbVar.addView(this.b, vxe.o(-1, -1));
        this.b.setOnScrollListener(new tp2(this, (byte) 19));
        this.b.setOnItemClickListener(new tf5(this));
        xr4 xr4Var = new xr4(this.resourceProvider, context, false);
        this.w = xr4Var;
        is9.b(xr4Var);
        uy0Var.addView(this.w, xr4.b());
        this.w.setOnClickListener(new View.OnClickListener(this) { // from class: sf5
            public final /* synthetic */ xf5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        xf5 xf5Var = this.b;
                        xf5Var.O.n(xf5Var.E != null, new tb5(xf5Var, (byte) 8), new o1(xf5Var, (byte) 24), 0);
                        xf5Var.S.H(0);
                        xf5Var.S.K(43);
                        xf5Var.f.d();
                        break;
                    default:
                        xf5 xf5Var2 = this.b;
                        if (!xf5Var2.N) {
                            if (xf5Var2.c.a.length() != 0) {
                                xf5Var2.N = true;
                                gl.u1(xf5Var2.c);
                                xf5Var2.c.setEnabled(false);
                                if (!xf5Var2.O.g()) {
                                    xr4 xr4Var2 = xf5Var2.w;
                                    if (xr4Var2 != null) {
                                        xr4Var2.f(true, true);
                                    }
                                    xf5Var2.W = xf5Var2.getMessagesController().S(xf5Var2.c.getText().toString(), xf5Var2.L, null, xf5Var2.Q, xf5Var2.T, xf5Var2.V, xf5Var2.U, xf5Var2.X, xf5Var2);
                                    break;
                                } else {
                                    xf5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) xf5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                gl.A3(xf5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.w.setContentDescription(ue6.M0(2131751311, null));
        this.w.c.setImageResource(R.drawable.checkbig);
        return this.fragmentView;
    }

    @Override // xq5
    public final boolean d() {
        return true;
    }

    public final /* synthetic */ void d0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(vi7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = fg7.s5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof ag5) {
                        ((ag5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == or7.S) {
            this.W = 0;
            this.N = false;
            xr4 xr4Var = this.w;
            if (xr4Var != null) {
                xr4Var.f(false, true);
            }
            tv3 tv3Var = this.c;
            if (tv3Var != null) {
                tv3Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == or7.R) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            wf5 wf5Var = this.Z;
            if (wf5Var != null) {
                wf5Var.a(this, longValue);
            } else {
                or7.f(this.currentAccount).k(or7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new ov1(bundle), true);
            }
            if (this.G == null && this.H == null && this.I == null) {
                return;
            }
            getMessagesController().z(longValue, null, this.G, this.H, this.I, this.K, this.J, this.E, this.F, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        if (this.O.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return dialog != this.O.c && super.dismissDialogOnPause(dialog);
    }

    public final void e0(boolean z, boolean z2) {
        if (this.f == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (!z2) {
            ri1 ri1Var = this.f;
            if (z) {
                ri1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            ri1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            ri1 ri1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ri1Var2, (Property<ri1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<si1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            ri1 ri1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(ri1Var3, (Property<ri1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<si1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new eh4((byte) 6, this, z));
        this.h.start();
    }

    @Override // xq5
    public final sh8 getCloseIntoObject() {
        return null;
    }

    @Override // xq5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l7));
        arrayList.add(new eub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.m7));
        arrayList.add(new eub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.n7));
        arrayList.add(new eub(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Oi));
        arrayList.add(new eub(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Pi));
        arrayList.add(new eub(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.k6));
        arrayList.add(new eub(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l6));
        arrayList.add(new eub(this.b, 4, new Class[]{ag5.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.Ri));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.O.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        tv3 tv3Var = this.c;
        if (tv3Var == null || !tv3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        tv3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        xf5 xf5Var;
        or7.f(this.currentAccount).b(this, 2);
        or7.f(this.currentAccount).b(this, or7.R);
        or7.f(this.currentAccount).b(this, or7.S);
        yq5 yq5Var = new yq5(2, true, true);
        this.O = yq5Var;
        yq5Var.a = this;
        yq5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = ute.c(i, 1, longArray[i], this.L);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.L.size(); i2++) {
            Long l = (Long) this.L.get(i2);
            if (getMessagesController().X1(l) == null) {
                arrayList.add(l);
            }
        }
        if (arrayList.isEmpty()) {
            xf5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            xf5Var = this;
            vi7.a0(this.currentAccount).a.c(new e95(xf5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                zd4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                xf5Var.getMessagesController().i4((TLRPC.User) obj, true, false);
            }
        }
        xf5Var.X = xf5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.f(this.currentAccount).n(this, 2);
        or7.f(this.currentAccount).n(this, or7.R);
        or7.f(this.currentAccount).n(this, or7.S);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        tv3 tv3Var = this.c;
        if (tv3Var != null) {
            tv3Var.q();
        }
        gl.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        tv3 tv3Var = this.c;
        if (tv3Var != null) {
            tv3Var.u();
        }
        this.O.i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.O.j(i, strArr, iArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        tv3 tv3Var = this.c;
        if (tv3Var != null) {
            tv3Var.v();
        }
        vf5 vf5Var = this.a;
        if (vf5Var != null) {
            vf5Var.f();
        }
        this.O.k();
        gl.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            xr4 xr4Var = this.w;
            if (xr4Var != null) {
                xr4Var.updateColors();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        try {
            ub9 ub9Var = this.b;
            if (ub9Var != null) {
                ub9Var.D1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            tv3 tv3Var = this.c;
            if (tv3Var == null || tv3Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(etb.G6));
            this.c.getEditText().u(getThemedColor(etb.k6), getThemedColor(etb.l6), getThemedColor(etb.p7));
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            tv3 tv3Var = this.c;
            mv3 mv3Var = tv3Var.a;
            mv3Var.requestFocus();
            sv3 sv3Var = tv3Var.Q;
            if (sv3Var != null) {
                ((j22) ((sed) sv3Var).a).w(mv3Var);
            } else {
                gl.F3(mv3Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        yq5 yq5Var = this.O;
        if (yq5Var != null) {
            yq5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            tv3 tv3Var = this.c;
            if (tv3Var != null) {
                tv3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        yq5 yq5Var = this.O;
        if (yq5Var != null && (str = yq5Var.f) != null) {
            bundle.putString("path", str);
        }
        tv3 tv3Var = this.c;
        if (tv3Var != null) {
            String obj = tv3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // xq5
    public final boolean x() {
        return false;
    }

    @Override // xq5
    public final void U() {
    }
}
