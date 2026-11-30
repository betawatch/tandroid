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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ze5 extends e implements hq7, bq5 {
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
    public cq5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public p59 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public ve4 Y;
    public ye5 Z;
    public xe5 a;
    public ra9 b;
    public vu3 c;
    public mb0 d;
    public b81 e;
    public fi1 f;
    public AnimatorSet h;
    public gi1 n;
    public final rb0 r;
    public FrameLayout s;
    public br4 w;
    public m8 x;
    public Drawable y;

    public ze5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new rb0((trb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // bq5
    public final void G(float f) {
        gi1 gi1Var = this.n;
        if (gi1Var == null) {
            return;
        }
        gi1Var.setProgress(f);
    }

    @Override // bq5
    public final void N(boolean z, boolean z2) {
        gi1 gi1Var = this.n;
        if (gi1Var == null) {
            return;
        }
        gi1Var.setProgress(0.0f);
    }

    @Override // bq5
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hl.d3(new ai1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.H6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.n6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    public final String b0(int i) {
        return getMessagesController().X1((Long) this.L.get(i)).first_name;
    }

    public final /* synthetic */ void c0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(uh7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0316  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        vu3 vu3Var = this.c;
        if (vu3Var != null) {
            vu3Var.o();
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(xd6.M0(2131748019, null));
        a aVar = this.actionBar;
        int i = xrb.a7;
        vsb.h(i, getResourceProvider(), aVar);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 25));
        byte b3 = 3;
        jy0 jy0Var = new jy0(this, context, b3);
        vsb.h(i, getResourceProvider(), jy0Var);
        this.fragmentView = jy0Var;
        jy0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        byte b4 = 10;
        this.fragmentView.setOnTouchListener(new e02((byte) 10));
        this.y = context.getResources().getDrawable(R.drawable.greydivider_top).mutate();
        lsb lsbVar = new lsb((byte) 8, context, this);
        lsbVar.setOrientation(1);
        jy0Var.addView(lsbVar, rwe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        int M = hl.M(16.0f);
        int i2 = xrb.d6;
        InsetDrawable d0 = xrb.d0(M, getThemedColor(i2));
        rsb M2 = vsb.M(i2);
        trb resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        vsb.j(frameLayout, d0, M2, null, resourceProvider);
        lsbVar.addView(this.s, rwe.k(9.0f, 0.0f, 9.0f, 0.0f, -1, -2));
        mb0 mb0Var = new mb0((byte) 5, context, this);
        this.d = mb0Var;
        int i3 = this.Q;
        mb0Var.setRoundRadius(hl.M(i3 == 5 ? 16.0f : 32.0f));
        rb0 rb0Var = this.r;
        rb0Var.j(5L, null, null, null);
        this.d.setImageDrawable(rb0Var);
        this.d.setContentDescription(xd6.M0(2131752080, null));
        FrameLayout frameLayout2 = this.s;
        mb0 mb0Var2 = this.d;
        boolean z = xd6.a0;
        frameLayout2.addView(mb0Var2, rwe.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 16.0f, z ? 16.0f : 0.0f, 16.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        b81 b81Var = new b81(this, context, paint, b4);
        this.e = b81Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = xd6.a0;
        frameLayout3.addView(b81Var, rwe.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 16.0f, z2 ? 16.0f : 0.0f, 16.0f));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: ue5
            public final /* synthetic */ ze5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b2) {
                    case 0:
                        ze5 ze5Var = this.b;
                        ze5Var.O.n(ze5Var.E != null, new ub5(ze5Var, (byte) 5), new o1(ze5Var, (byte) 23), 0);
                        ze5Var.S.H(0);
                        ze5Var.S.K(43);
                        ze5Var.f.d();
                        break;
                    default:
                        ze5 ze5Var2 = this.b;
                        if (!ze5Var2.N) {
                            if (ze5Var2.c.a.length() != 0) {
                                ze5Var2.N = true;
                                hl.u1(ze5Var2.c);
                                ze5Var2.c.setEnabled(false);
                                if (!ze5Var2.O.g()) {
                                    br4 br4Var = ze5Var2.w;
                                    if (br4Var != null) {
                                        br4Var.f(true, true);
                                    }
                                    ze5Var2.W = ze5Var2.getMessagesController().S(ze5Var2.c.getText().toString(), ze5Var2.L, null, ze5Var2.Q, ze5Var2.T, ze5Var2.V, ze5Var2.U, ze5Var2.X, ze5Var2);
                                    break;
                                } else {
                                    ze5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) ze5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                hl.A3(ze5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.S = new p59(R.raw.camera, hl.M(60.0f), hl.M(60.0f), false, null);
        fi1 fi1Var = new fi1(b3, context, this);
        this.f = fi1Var;
        fi1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.S);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(hl.M(0.0f), 0, 0, hl.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        fi1 fi1Var2 = this.f;
        boolean z3 = xd6.a0;
        frameLayout4.addView(fi1Var2, rwe.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 16.0f, z3 ? 15.0f : 0.0f, 16.0f));
        gi1 gi1Var = new gi1(this, context, b);
        this.n = gi1Var;
        gi1Var.setSize(hl.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        gi1 gi1Var2 = this.n;
        boolean z4 = xd6.a0;
        frameLayout5.addView(gi1Var2, rwe.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 16.0f, z4 ? 16.0f : 0.0f, 16.0f));
        d0(false, false);
        vu3 vu3Var2 = new vu3(context, jy0Var, this, 0, false, null);
        this.c = vu3Var2;
        vu3Var2.setHint(xd6.M0((i3 == 0 || i3 == 4 || i3 == 5) ? 2131751079 : 2131751078, null));
        String str = this.P;
        if (str != null) {
            this.c.setText(str);
            vu3 vu3Var3 = this.c;
            vu3Var3.setSelection(vu3Var3.getText().length());
            this.P = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.L.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                ed4.g(e, true);
            }
            if (size == 2) {
                str2 = xd6.a0("GroupCreateMembersTwo", null, 2131749196, f.first_name, b0(0));
            } else if (size == 3) {
                str2 = xd6.a0("GroupCreateMembersThree", null, 2131749197, f.first_name, b0(0), b0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = xd6.a0("GroupCreateMembersFive", null, 2131749199, f.first_name, b0(0), b0(1), b0(2), b0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    vu3 vu3Var4 = this.c;
                    vu3Var4.w(0, vu3Var4.getText().length());
                }
            } else {
                str2 = xd6.a0("GroupCreateMembersFour", null, 2131749198, f.first_name, b0(0), b0(1), b0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        FrameLayout frameLayout6 = this.s;
        vu3 vu3Var5 = this.c;
        boolean z5 = xd6.a0;
        frameLayout6.addView(vu3Var5, rwe.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        ra9 ra9Var = new ra9(context, null);
        this.b = ra9Var;
        ra9Var.u1();
        this.Y = new ve4(1, this.b);
        ra9 ra9Var2 = this.b;
        xe5 xe5Var = new xe5(this, context);
        this.a = xe5Var;
        ra9Var2.setAdapter(xe5Var);
        this.b.setLayoutManager(this.Y);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(xd6.a0 ? 1 : 2);
        lsbVar.addView(this.b, rwe.o(-1, -1));
        this.b.setOnScrollListener(new dp2(this, (byte) 18));
        this.b.setOnItemClickListener(new ve5(this));
        br4 br4Var = new br4(this.resourceProvider, context, false);
        this.w = br4Var;
        er9.c(br4Var);
        jy0Var.addView(this.w, br4.b());
        this.w.setOnClickListener(new View.OnClickListener(this) { // from class: ue5
            public final /* synthetic */ ze5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        ze5 ze5Var = this.b;
                        ze5Var.O.n(ze5Var.E != null, new ub5(ze5Var, (byte) 5), new o1(ze5Var, (byte) 23), 0);
                        ze5Var.S.H(0);
                        ze5Var.S.K(43);
                        ze5Var.f.d();
                        break;
                    default:
                        ze5 ze5Var2 = this.b;
                        if (!ze5Var2.N) {
                            if (ze5Var2.c.a.length() != 0) {
                                ze5Var2.N = true;
                                hl.u1(ze5Var2.c);
                                ze5Var2.c.setEnabled(false);
                                if (!ze5Var2.O.g()) {
                                    br4 br4Var2 = ze5Var2.w;
                                    if (br4Var2 != null) {
                                        br4Var2.f(true, true);
                                    }
                                    ze5Var2.W = ze5Var2.getMessagesController().S(ze5Var2.c.getText().toString(), ze5Var2.L, null, ze5Var2.Q, ze5Var2.T, ze5Var2.V, ze5Var2.U, ze5Var2.X, ze5Var2);
                                    break;
                                } else {
                                    ze5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) ze5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                hl.A3(ze5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.w.setContentDescription(xd6.M0(2131751311, null));
        this.w.c.setImageResource(R.drawable.checkbig);
        return this.fragmentView;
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
            fi1 fi1Var = this.f;
            if (z) {
                fi1Var.setAlpha(1.0f);
                this.f.setVisibility(4);
                this.n.setAlpha(1.0f);
                this.n.setVisibility(0);
                return;
            }
            fi1Var.setAlpha(1.0f);
            this.f.setVisibility(0);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(4);
            return;
        }
        this.h = new AnimatorSet();
        if (z) {
            this.n.setVisibility(0);
            AnimatorSet animatorSet2 = this.h;
            fi1 fi1Var2 = this.f;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(fi1Var2, (Property<fi1, Float>) property, 0.0f), ObjectAnimator.ofFloat(this.n, (Property<gi1, Float>) property, 1.0f));
        } else {
            this.f.setVisibility(0);
            AnimatorSet animatorSet3 = this.h;
            fi1 fi1Var3 = this.f;
            Property property2 = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(fi1Var3, (Property<fi1, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<gi1, Float>) property2, 0.0f));
        }
        this.h.setDuration(180L);
        this.h.addListener(new jg4((byte) 6, this, z));
        this.h.start();
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = ef7.s5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof df5) {
                        ((df5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == lq7.S) {
            this.W = 0;
            this.N = false;
            br4 br4Var = this.w;
            if (br4Var != null) {
                br4Var.f(false, true);
            }
            vu3 vu3Var = this.c;
            if (vu3Var != null) {
                vu3Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == lq7.R) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            ye5 ye5Var = this.Z;
            if (ye5Var != null) {
                ye5Var.a(this, longValue);
            } else {
                lq7.f(this.currentAccount).k(lq7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", longValue);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new cv1(bundle), true);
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

    @Override // bq5
    public final boolean f() {
        return true;
    }

    @Override // bq5
    public final ng8 getCloseIntoObject() {
        return null;
    }

    @Override // bq5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l7));
        arrayList.add(new xsb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.m7));
        arrayList.add(new xsb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.n7));
        arrayList.add(new xsb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Oi));
        arrayList.add(new xsb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Pi));
        arrayList.add(new xsb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.k6));
        arrayList.add(new xsb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l6));
        arrayList.add(new xsb(this.b, 4, new Class[]{df5.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.Ri));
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
        vu3 vu3Var = this.c;
        if (vu3Var == null || !vu3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        vu3Var.k(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ze5 ze5Var;
        lq7.f(this.currentAccount).b(this, 2);
        lq7.f(this.currentAccount).b(this, lq7.R);
        lq7.f(this.currentAccount).b(this, lq7.S);
        cq5 cq5Var = new cq5(2, true, true);
        this.O = cq5Var;
        cq5Var.a = this;
        cq5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = rse.c(i, 1, longArray[i], this.L);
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
            ze5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            ze5Var = this;
            uh7.a0(this.currentAccount).a.c(new h85(ze5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                ed4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ze5Var.getMessagesController().i4((TLRPC.User) obj, true, false);
            }
        }
        ze5Var.X = ze5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.f(this.currentAccount).n(this, 2);
        lq7.f(this.currentAccount).n(this, lq7.R);
        lq7.f(this.currentAccount).n(this, lq7.S);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        vu3 vu3Var = this.c;
        if (vu3Var != null) {
            vu3Var.o();
        }
        hl.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        vu3 vu3Var = this.c;
        if (vu3Var != null) {
            vu3Var.r();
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
        vu3 vu3Var = this.c;
        if (vu3Var != null) {
            vu3Var.s();
        }
        xe5 xe5Var = this.a;
        if (xe5Var != null) {
            xe5Var.f();
        }
        this.O.k();
        hl.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            br4 br4Var = this.w;
            if (br4Var != null) {
                br4Var.updateColors();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        try {
            ra9 ra9Var = this.b;
            if (ra9Var != null) {
                ra9Var.A1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            vu3 vu3Var = this.c;
            if (vu3Var == null || vu3Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(xrb.G6));
            this.c.getEditText().u(getThemedColor(xrb.k6), getThemedColor(xrb.l6), getThemedColor(xrb.p7));
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            qu3 qu3Var = this.c.a;
            qu3Var.requestFocus();
            hl.F3(qu3Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        cq5 cq5Var = this.O;
        if (cq5Var != null) {
            cq5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            vu3 vu3Var = this.c;
            if (vu3Var != null) {
                vu3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        cq5 cq5Var = this.O;
        if (cq5Var != null && (str = cq5Var.f) != null) {
            bundle.putString("path", str);
        }
        vu3 vu3Var = this.c;
        if (vu3Var != null) {
            String obj = vu3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // bq5
    public final boolean w() {
        return false;
    }

    @Override // bq5
    public final void S() {
    }
}
