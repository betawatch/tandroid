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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yf5 extends e implements jr7, yq5 {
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
    public zq5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public r69 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public rf4 Y;
    public xf5 Z;
    public wf5 a;
    public tb9 b;
    public uv3 c;
    public wb0 d;
    public m81 e;
    public ri1 f;
    public AnimatorSet h;
    public si1 n;
    public final bc0 r;
    public FrameLayout s;
    public yr4 w;
    public m8 x;
    public Drawable y;

    public yf5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new bc0((ysb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // yq5
    public final void H(float f) {
        si1 si1Var = this.n;
        if (si1Var == null) {
            return;
        }
        si1Var.setProgress(f);
    }

    @Override // yq5
    public final void O(boolean z, boolean z2) {
        si1 si1Var = this.n;
        if (si1Var == null) {
            return;
        }
        si1Var.setProgress(0.0f);
    }

    @Override // yq5
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new mi1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.H6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.n6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    public final String b0(int i) {
        return getMessagesController().X1((Long) this.L.get(i)).first_name;
    }

    public final /* synthetic */ void c0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(vi7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0316  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        uv3 uv3Var = this.c;
        if (uv3Var != null) {
            uv3Var.q();
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ve6.M0(2131748019, null));
        a aVar = this.actionBar;
        int i = ctb.a7;
        aub.h(i, getResourceProvider(), aVar);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 24));
        byte b3 = 3;
        uy0 uy0Var = new uy0(this, context, b3);
        aub.h(i, getResourceProvider(), uy0Var);
        this.fragmentView = uy0Var;
        uy0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        byte b4 = 10;
        this.fragmentView.setOnTouchListener(new q02((byte) 10));
        this.y = context.getResources().getDrawable(R.drawable.greydivider_top).mutate();
        qtb qtbVar = new qtb((byte) 8, context, this);
        qtbVar.setOrientation(1);
        uy0Var.addView(qtbVar, uxe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        int M = gl.M(16.0f);
        int i2 = ctb.d6;
        InsetDrawable d0 = ctb.d0(M, getThemedColor(i2));
        wtb M2 = aub.M(i2);
        ysb resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        aub.j(frameLayout, d0, M2, null, resourceProvider);
        qtbVar.addView(this.s, uxe.k(9.0f, 0.0f, 9.0f, 0.0f, -1, -2));
        wb0 wb0Var = new wb0((byte) 5, context, this);
        this.d = wb0Var;
        int i3 = this.Q;
        wb0Var.setRoundRadius(gl.M(i3 == 5 ? 16.0f : 32.0f));
        bc0 bc0Var = this.r;
        bc0Var.j(5L, null, null, null);
        this.d.setImageDrawable(bc0Var);
        this.d.setContentDescription(ve6.M0(2131752080, null));
        FrameLayout frameLayout2 = this.s;
        wb0 wb0Var2 = this.d;
        boolean z = ve6.a0;
        frameLayout2.addView(wb0Var2, uxe.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 16.0f, z ? 16.0f : 0.0f, 16.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        m81 m81Var = new m81(this, context, paint, b4);
        this.e = m81Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = ve6.a0;
        frameLayout3.addView(m81Var, uxe.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 16.0f, z2 ? 16.0f : 0.0f, 16.0f));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: tf5
            public final /* synthetic */ yf5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b2) {
                    case 0:
                        yf5 yf5Var = this.b;
                        yf5Var.O.n(yf5Var.E != null, new kc5(yf5Var, (byte) 6), new o1(yf5Var, (byte) 24), 0);
                        yf5Var.S.H(0);
                        yf5Var.S.K(43);
                        yf5Var.f.d();
                        break;
                    default:
                        yf5 yf5Var2 = this.b;
                        if (!yf5Var2.N) {
                            if (yf5Var2.c.a.length() != 0) {
                                yf5Var2.N = true;
                                gl.u1(yf5Var2.c);
                                yf5Var2.c.setEnabled(false);
                                if (!yf5Var2.O.g()) {
                                    yr4 yr4Var = yf5Var2.w;
                                    if (yr4Var != null) {
                                        yr4Var.f(true, true);
                                    }
                                    yf5Var2.W = yf5Var2.getMessagesController().S(yf5Var2.c.getText().toString(), yf5Var2.L, null, yf5Var2.Q, yf5Var2.T, yf5Var2.V, yf5Var2.U, yf5Var2.X, yf5Var2);
                                    break;
                                } else {
                                    yf5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) yf5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                gl.A3(yf5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.S = new r69(R.raw.camera, gl.M(60.0f), gl.M(60.0f), false, null);
        ri1 ri1Var = new ri1(b3, context, this);
        this.f = ri1Var;
        ri1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.S);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(gl.M(0.0f), 0, 0, gl.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        ri1 ri1Var2 = this.f;
        boolean z3 = ve6.a0;
        frameLayout4.addView(ri1Var2, uxe.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 16.0f, z3 ? 15.0f : 0.0f, 16.0f));
        si1 si1Var = new si1(this, context, b);
        this.n = si1Var;
        si1Var.setSize(gl.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        si1 si1Var2 = this.n;
        boolean z4 = ve6.a0;
        frameLayout5.addView(si1Var2, uxe.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 16.0f, z4 ? 16.0f : 0.0f, 16.0f));
        d0(false, false);
        uv3 uv3Var2 = new uv3(context, uy0Var, this, 0, false, null);
        this.c = uv3Var2;
        uv3Var2.setHint(ve6.M0((i3 == 0 || i3 == 4 || i3 == 5) ? 2131751079 : 2131751078, null));
        String str = this.P;
        if (str != null) {
            this.c.setText(str);
            uv3 uv3Var3 = this.c;
            uv3Var3.setSelection(uv3Var3.getText().length());
            this.P = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.L.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                ae4.g(e, true);
            }
            if (size == 2) {
                str2 = ve6.a0("GroupCreateMembersTwo", null, 2131749196, f.first_name, b0(0));
            } else if (size == 3) {
                str2 = ve6.a0("GroupCreateMembersThree", null, 2131749197, f.first_name, b0(0), b0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = ve6.a0("GroupCreateMembersFive", null, 2131749199, f.first_name, b0(0), b0(1), b0(2), b0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    uv3 uv3Var4 = this.c;
                    uv3Var4.A(0, uv3Var4.getText().length());
                }
            } else {
                str2 = ve6.a0("GroupCreateMembersFour", null, 2131749198, f.first_name, b0(0), b0(1), b0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        FrameLayout frameLayout6 = this.s;
        uv3 uv3Var5 = this.c;
        boolean z5 = ve6.a0;
        frameLayout6.addView(uv3Var5, uxe.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        tb9 tb9Var = new tb9(context, null);
        this.b = tb9Var;
        tb9Var.x1();
        this.Y = new rf4(1, this.b);
        tb9 tb9Var2 = this.b;
        wf5 wf5Var = new wf5(this, context);
        this.a = wf5Var;
        tb9Var2.setAdapter(wf5Var);
        this.b.setLayoutManager(this.Y);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(ve6.a0 ? 1 : 2);
        qtbVar.addView(this.b, uxe.o(-1, -1));
        this.b.setOnScrollListener(new tp2(this, (byte) 19));
        this.b.setOnItemClickListener(new uf5(this));
        yr4 yr4Var = new yr4(this.resourceProvider, context, false);
        this.w = yr4Var;
        gs9.b(yr4Var);
        uy0Var.addView(this.w, yr4.b());
        this.w.setOnClickListener(new View.OnClickListener(this) { // from class: tf5
            public final /* synthetic */ yf5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        yf5 yf5Var = this.b;
                        yf5Var.O.n(yf5Var.E != null, new kc5(yf5Var, (byte) 6), new o1(yf5Var, (byte) 24), 0);
                        yf5Var.S.H(0);
                        yf5Var.S.K(43);
                        yf5Var.f.d();
                        break;
                    default:
                        yf5 yf5Var2 = this.b;
                        if (!yf5Var2.N) {
                            if (yf5Var2.c.a.length() != 0) {
                                yf5Var2.N = true;
                                gl.u1(yf5Var2.c);
                                yf5Var2.c.setEnabled(false);
                                if (!yf5Var2.O.g()) {
                                    yr4 yr4Var2 = yf5Var2.w;
                                    if (yr4Var2 != null) {
                                        yr4Var2.f(true, true);
                                    }
                                    yf5Var2.W = yf5Var2.getMessagesController().S(yf5Var2.c.getText().toString(), yf5Var2.L, null, yf5Var2.Q, yf5Var2.T, yf5Var2.V, yf5Var2.U, yf5Var2.X, yf5Var2);
                                    break;
                                } else {
                                    yf5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) yf5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                gl.A3(yf5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.w.setContentDescription(ve6.M0(2131751311, null));
        this.w.c.setImageResource(R.drawable.checkbig);
        return this.fragmentView;
    }

    @Override // yq5
    public final boolean d() {
        return true;
    }

    public final void d0(boolean z, boolean z2) {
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
        this.h.addListener(new fh4((byte) 6, this, z));
        this.h.start();
    }

    @Override // jr7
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
                    if (childAt instanceof bg5) {
                        ((bg5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == nr7.S) {
            this.W = 0;
            this.N = false;
            yr4 yr4Var = this.w;
            if (yr4Var != null) {
                yr4Var.f(false, true);
            }
            uv3 uv3Var = this.c;
            if (uv3Var != null) {
                uv3Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == nr7.R) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            xf5 xf5Var = this.Z;
            if (xf5Var != null) {
                xf5Var.a(this, longValue);
            } else {
                nr7.f(this.currentAccount).k(nr7.s, new Object[0]);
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

    @Override // yq5
    public final rh8 getCloseIntoObject() {
        return null;
    }

    @Override // yq5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l7));
        arrayList.add(new cub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.m7));
        arrayList.add(new cub(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.n7));
        arrayList.add(new cub(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Oi));
        arrayList.add(new cub(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Pi));
        arrayList.add(new cub(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.k6));
        arrayList.add(new cub(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l6));
        arrayList.add(new cub(this.b, 4, new Class[]{bg5.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.Ri));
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
        uv3 uv3Var = this.c;
        if (uv3Var == null || !uv3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        uv3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yf5 yf5Var;
        nr7.f(this.currentAccount).b(this, 2);
        nr7.f(this.currentAccount).b(this, nr7.R);
        nr7.f(this.currentAccount).b(this, nr7.S);
        zq5 zq5Var = new zq5(2, true, true);
        this.O = zq5Var;
        zq5Var.a = this;
        zq5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = tte.c(i, 1, longArray[i], this.L);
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
            yf5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            yf5Var = this;
            vi7.a0(this.currentAccount).a.c(new f95(yf5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                ae4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                yf5Var.getMessagesController().i4((TLRPC.User) obj, true, false);
            }
        }
        yf5Var.X = yf5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nr7.f(this.currentAccount).n(this, 2);
        nr7.f(this.currentAccount).n(this, nr7.R);
        nr7.f(this.currentAccount).n(this, nr7.S);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        uv3 uv3Var = this.c;
        if (uv3Var != null) {
            uv3Var.q();
        }
        gl.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        uv3 uv3Var = this.c;
        if (uv3Var != null) {
            uv3Var.u();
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
        uv3 uv3Var = this.c;
        if (uv3Var != null) {
            uv3Var.v();
        }
        wf5 wf5Var = this.a;
        if (wf5Var != null) {
            wf5Var.f();
        }
        this.O.k();
        gl.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            yr4 yr4Var = this.w;
            if (yr4Var != null) {
                yr4Var.updateColors();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
        try {
            tb9 tb9Var = this.b;
            if (tb9Var != null) {
                tb9Var.D1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            uv3 uv3Var = this.c;
            if (uv3Var == null || uv3Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(ctb.G6));
            this.c.getEditText().u(getThemedColor(ctb.k6), getThemedColor(ctb.l6), getThemedColor(ctb.p7));
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            uv3 uv3Var = this.c;
            nv3 nv3Var = uv3Var.a;
            nv3Var.requestFocus();
            tv3 tv3Var = uv3Var.Q;
            if (tv3Var != null) {
                ((j22) ((red) tv3Var).a).w(nv3Var);
            } else {
                gl.F3(nv3Var);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        zq5 zq5Var = this.O;
        if (zq5Var != null) {
            zq5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            uv3 uv3Var = this.c;
            if (uv3Var != null) {
                uv3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        zq5 zq5Var = this.O;
        if (zq5Var != null && (str = zq5Var.f) != null) {
            bundle.putString("path", str);
        }
        uv3 uv3Var = this.c;
        if (uv3Var != null) {
            String obj = uv3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // yq5
    public final boolean x() {
        return false;
    }

    @Override // yq5
    public final void T() {
    }
}
