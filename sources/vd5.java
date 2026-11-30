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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vd5 extends e implements ap7, xo5 {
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
    public yo5 O;
    public String P;
    public final int Q;
    public final boolean R;
    public j49 S;
    public final boolean T;
    public String U;
    public final Location V;
    public int W;
    public int X;
    public pe4 Y;
    public ud5 Z;
    public td5 a;
    public l99 b;
    public su3 c;
    public mb0 d;
    public b81 e;
    public fi1 f;
    public AnimatorSet h;
    public gi1 n;
    public final rb0 r;
    public FrameLayout s;
    public wq4 w;
    public m8 x;
    public Drawable y;

    public vd5(Bundle bundle) {
        super(bundle);
        this.Q = bundle.getInt("chatType", 0);
        this.r = new rb0((kqb) null);
        this.U = bundle.getString("address");
        this.V = (Location) bundle.getParcelable("location");
        this.T = bundle.getBoolean("forImport", false);
        this.P = bundle.getString("title", null);
        this.R = bundle.getBoolean("canToggleTopics", true);
    }

    @Override // xo5
    public final void G(float f) {
        gi1 gi1Var = this.n;
        if (gi1Var == null) {
            return;
        }
        gi1Var.setProgress(f);
    }

    @Override // xo5
    public final void N(boolean z, boolean z2) {
        gi1 gi1Var = this.n;
        if (gi1Var == null) {
            return;
        }
        gi1Var.setProgress(0.0f);
    }

    @Override // xo5
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new ai1((e) this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 4));
    }

    public final String a0(int i) {
        return getMessagesController().X1((Long) this.L.get(i)).first_name;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.H6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.n6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    public final /* synthetic */ void b0(ArrayList arrayList, ArrayList arrayList2, CountDownLatch countDownLatch) {
        arrayList.addAll(rg7.a0(this.currentAccount).k0(arrayList2));
        countDownLatch.countDown();
    }

    public final void c0(boolean z, boolean z2) {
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
        this.h.addListener(new dg4((byte) 6, this, z));
        this.h.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0316  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        su3 su3Var = this.c;
        if (su3Var != null) {
            su3Var.o();
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(sc6.M0(2131748019, null));
        a aVar = this.actionBar;
        int i = pqb.a7;
        nrb.h(i, getResourceProvider(), aVar);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 25));
        byte b3 = 3;
        jy0 jy0Var = new jy0(this, context, b3);
        nrb.h(i, getResourceProvider(), jy0Var);
        this.fragmentView = jy0Var;
        jy0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        byte b4 = 10;
        this.fragmentView.setOnTouchListener(new e02((byte) 10));
        this.y = context.getResources().getDrawable(R.drawable.greydivider_top).mutate();
        drb drbVar = new drb((byte) 8, context, this);
        drbVar.setOrientation(1);
        jy0Var.addView(drbVar, que.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s = frameLayout;
        int M = gl.M(16.0f);
        int i2 = pqb.d6;
        InsetDrawable d0 = pqb.d0(M, getThemedColor(i2));
        jrb M2 = nrb.M(i2);
        kqb resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        nrb.j(frameLayout, d0, M2, null, resourceProvider);
        drbVar.addView(this.s, que.k(9.0f, 0.0f, 9.0f, 0.0f, -1, -2));
        mb0 mb0Var = new mb0((byte) 5, context, this);
        this.d = mb0Var;
        int i3 = this.Q;
        mb0Var.setRoundRadius(gl.M(i3 == 5 ? 16.0f : 32.0f));
        rb0 rb0Var = this.r;
        rb0Var.j(5L, null, null, null);
        this.d.setImageDrawable(rb0Var);
        this.d.setContentDescription(sc6.M0(2131752080, null));
        FrameLayout frameLayout2 = this.s;
        mb0 mb0Var2 = this.d;
        boolean z = sc6.a0;
        frameLayout2.addView(mb0Var2, que.d(64, 64.0f, (z ? 5 : 3) | 48, z ? 0.0f : 16.0f, 16.0f, z ? 16.0f : 0.0f, 16.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        b81 b81Var = new b81(this, context, paint, b4);
        this.e = b81Var;
        FrameLayout frameLayout3 = this.s;
        boolean z2 = sc6.a0;
        frameLayout3.addView(b81Var, que.d(64, 64.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 16.0f, 16.0f, z2 ? 16.0f : 0.0f, 16.0f));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: qd5
            public final /* synthetic */ vd5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b2) {
                    case 0:
                        vd5 vd5Var = this.b;
                        vd5Var.O.n(vd5Var.E != null, new ib5(vd5Var, (byte) 3), new o1(vd5Var, (byte) 23), 0);
                        vd5Var.S.H(0);
                        vd5Var.S.K(43);
                        vd5Var.f.d();
                        break;
                    default:
                        vd5 vd5Var2 = this.b;
                        if (!vd5Var2.N) {
                            if (vd5Var2.c.a.length() != 0) {
                                vd5Var2.N = true;
                                gl.u1(vd5Var2.c);
                                vd5Var2.c.setEnabled(false);
                                if (!vd5Var2.O.g()) {
                                    wq4 wq4Var = vd5Var2.w;
                                    if (wq4Var != null) {
                                        wq4Var.f(true, true);
                                    }
                                    vd5Var2.W = vd5Var2.getMessagesController().S(vd5Var2.c.getText().toString(), vd5Var2.L, null, vd5Var2.Q, vd5Var2.T, vd5Var2.V, vd5Var2.U, vd5Var2.X, vd5Var2);
                                    break;
                                } else {
                                    vd5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) vd5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                gl.A3(vd5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.S = new j49(R.raw.camera, gl.M(60.0f), gl.M(60.0f), false, null);
        fi1 fi1Var = new fi1(b3, context, this);
        this.f = fi1Var;
        fi1Var.setScaleType(ImageView.ScaleType.CENTER);
        this.f.setAnimation(this.S);
        this.f.setEnabled(false);
        this.f.setClickable(false);
        this.f.setPadding(gl.M(0.0f), 0, 0, gl.M(1.0f));
        FrameLayout frameLayout4 = this.s;
        fi1 fi1Var2 = this.f;
        boolean z3 = sc6.a0;
        frameLayout4.addView(fi1Var2, que.d(64, 64.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 15.0f, 16.0f, z3 ? 15.0f : 0.0f, 16.0f));
        gi1 gi1Var = new gi1(this, context, b);
        this.n = gi1Var;
        gi1Var.setSize(gl.M(30.0f));
        this.n.setProgressColor(-1);
        this.n.setNoProgress(false);
        FrameLayout frameLayout5 = this.s;
        gi1 gi1Var2 = this.n;
        boolean z4 = sc6.a0;
        frameLayout5.addView(gi1Var2, que.d(64, 64.0f, (z4 ? 5 : 3) | 48, z4 ? 0.0f : 16.0f, 16.0f, z4 ? 16.0f : 0.0f, 16.0f));
        c0(false, false);
        su3 su3Var2 = new su3(context, jy0Var, this, 0, false, null);
        this.c = su3Var2;
        su3Var2.setHint(sc6.M0((i3 == 0 || i3 == 4 || i3 == 5) ? 2131751079 : 2131751078, null));
        String str = this.P;
        if (str != null) {
            this.c.setText(str);
            su3 su3Var3 = this.c;
            su3Var3.setSelection(su3Var3.getText().length());
            this.P = null;
        }
        TLRPC.User f = getUserConfig().f();
        int size = this.L.size() + 1;
        if (size >= 2 && size <= 5 && TextUtils.isEmpty(this.c.getText())) {
            String str2 = "";
            try {
            } catch (Exception e) {
                yc4.g(e, true);
            }
            if (size == 2) {
                str2 = sc6.a0("GroupCreateMembersTwo", null, 2131749196, f.first_name, a0(0));
            } else if (size == 3) {
                str2 = sc6.a0("GroupCreateMembersThree", null, 2131749197, f.first_name, a0(0), a0(1));
            } else if (size != 4) {
                if (size == 5) {
                    str2 = sc6.a0("GroupCreateMembersFive", null, 2131749199, f.first_name, a0(0), a0(1), a0(2), a0(3));
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.c.setText(str2);
                    su3 su3Var4 = this.c;
                    su3Var4.w(0, su3Var4.getText().length());
                }
            } else {
                str2 = sc6.a0("GroupCreateMembersFour", null, 2131749198, f.first_name, a0(0), a0(1), a0(2));
            }
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
        FrameLayout frameLayout6 = this.s;
        su3 su3Var5 = this.c;
        boolean z5 = sc6.a0;
        frameLayout6.addView(su3Var5, que.d(-1, -2.0f, 16, z5 ? 5.0f : 96.0f, 0.0f, z5 ? 96.0f : 5.0f, 0.0f));
        l99 l99Var = new l99(context, null);
        this.b = l99Var;
        l99Var.u1();
        this.Y = new pe4(1, this.b);
        l99 l99Var2 = this.b;
        td5 td5Var = new td5(this, context);
        this.a = td5Var;
        l99Var2.setAdapter(td5Var);
        this.b.setLayoutManager(this.Y);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setVerticalScrollbarPosition(sc6.a0 ? 1 : 2);
        drbVar.addView(this.b, que.o(-1, -1));
        this.b.setOnScrollListener(new cp2(this, (byte) 18));
        this.b.setOnItemClickListener(new rd5(this));
        wq4 wq4Var = new wq4(this.resourceProvider, context, false);
        this.w = wq4Var;
        uq9.c(wq4Var);
        jy0Var.addView(this.w, wq4.b());
        this.w.setOnClickListener(new View.OnClickListener(this) { // from class: qd5
            public final /* synthetic */ vd5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (b) {
                    case 0:
                        vd5 vd5Var = this.b;
                        vd5Var.O.n(vd5Var.E != null, new ib5(vd5Var, (byte) 3), new o1(vd5Var, (byte) 23), 0);
                        vd5Var.S.H(0);
                        vd5Var.S.K(43);
                        vd5Var.f.d();
                        break;
                    default:
                        vd5 vd5Var2 = this.b;
                        if (!vd5Var2.N) {
                            if (vd5Var2.c.a.length() != 0) {
                                vd5Var2.N = true;
                                gl.u1(vd5Var2.c);
                                vd5Var2.c.setEnabled(false);
                                if (!vd5Var2.O.g()) {
                                    wq4 wq4Var2 = vd5Var2.w;
                                    if (wq4Var2 != null) {
                                        wq4Var2.f(true, true);
                                    }
                                    vd5Var2.W = vd5Var2.getMessagesController().S(vd5Var2.c.getText().toString(), vd5Var2.L, null, vd5Var2.Q, vd5Var2.T, vd5Var2.V, vd5Var2.U, vd5Var2.X, vd5Var2);
                                    break;
                                } else {
                                    vd5Var2.M = true;
                                    break;
                                }
                            } else {
                                Vibrator vibrator = (Vibrator) vd5Var2.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                gl.A3(vd5Var2.c);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        this.w.setContentDescription(sc6.M0(2131751311, null));
        this.w.c.setImageResource(R.drawable.checkbig);
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == 2) {
            if (this.b != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int i3 = ce7.s5;
                if ((intValue & 2) == 0 && (intValue & 1) == 0 && (intValue & 4) == 0) {
                    return;
                }
                int childCount = this.b.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.b.getChildAt(i4);
                    if (childAt instanceof zd5) {
                        ((zd5) childAt).f(intValue);
                    }
                }
                return;
            }
            return;
        }
        if (i == ep7.S) {
            this.W = 0;
            this.N = false;
            wq4 wq4Var = this.w;
            if (wq4Var != null) {
                wq4Var.f(false, true);
            }
            su3 su3Var = this.c;
            if (su3Var != null) {
                su3Var.setEnabled(true);
                return;
            }
            return;
        }
        if (i == ep7.R) {
            this.W = 0;
            long longValue = ((Long) objArr[0]).longValue();
            ud5 ud5Var = this.Z;
            if (ud5Var != null) {
                ud5Var.a(this, longValue);
            } else {
                ep7.f(this.currentAccount).k(ep7.s, new Object[0]);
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

    @Override // xo5
    public final boolean f() {
        return true;
    }

    @Override // xo5
    public final ff8 getCloseIntoObject() {
        return null;
    }

    @Override // xo5
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l7));
        arrayList.add(new prb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.m7));
        arrayList.add(new prb(this.b, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.n7));
        arrayList.add(new prb(this.c, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Oi));
        arrayList.add(new prb(this.c, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Pi));
        arrayList.add(new prb(this.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.k6));
        arrayList.add(new prb(this.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l6));
        arrayList.add(new prb(this.b, 4, new Class[]{zd5.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.Ri));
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
        su3 su3Var = this.c;
        if (su3Var == null || !su3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        su3Var.k(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        vd5 vd5Var;
        ep7.f(this.currentAccount).b(this, 2);
        ep7.f(this.currentAccount).b(this, ep7.R);
        ep7.f(this.currentAccount).b(this, ep7.S);
        yo5 yo5Var = new yo5(2, true, true);
        this.O = yo5Var;
        yo5Var.a = this;
        yo5Var.b = this;
        long[] longArray = getArguments().getLongArray("result");
        if (longArray != null) {
            this.L = new ArrayList(longArray.length);
            int i = 0;
            while (i < longArray.length) {
                i = a2f.c(i, 1, longArray[i], this.L);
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
            vd5Var = this;
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ArrayList arrayList2 = new ArrayList();
            vd5Var = this;
            rg7.a0(this.currentAccount).a.c(new d75(vd5Var, arrayList2, arrayList, countDownLatch, (byte) 4));
            try {
                countDownLatch.await();
            } catch (Exception e) {
                yc4.g(e, true);
            }
            if (arrayList.size() != arrayList2.size() || arrayList2.isEmpty()) {
                return false;
            }
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                vd5Var.getMessagesController().i4((TLRPC.User) obj, true, false);
            }
        }
        vd5Var.X = vd5Var.getUserConfig().q0 * 60;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.f(this.currentAccount).n(this, 2);
        ep7.f(this.currentAccount).n(this, ep7.R);
        ep7.f(this.currentAccount).n(this, ep7.S);
        this.O.c();
        if (this.W != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.W, true);
        }
        su3 su3Var = this.c;
        if (su3Var != null) {
            su3Var.o();
        }
        gl.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        su3 su3Var = this.c;
        if (su3Var != null) {
            su3Var.r();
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
        su3 su3Var = this.c;
        if (su3Var != null) {
            su3Var.s();
        }
        td5 td5Var = this.a;
        if (td5Var != null) {
            td5Var.f();
        }
        this.O.k();
        gl.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            wq4 wq4Var = this.w;
            if (wq4Var != null) {
                wq4Var.updateColors();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            l99 l99Var = this.b;
            if (l99Var != null) {
                l99Var.A1();
                if (this.b.getFastScroll() != null) {
                    this.b.getFastScroll().invalidate();
                }
            }
            su3 su3Var = this.c;
            if (su3Var == null || su3Var.getEditText() == null) {
                return;
            }
            this.c.getEditText().setCursorColor(getThemedColor(pqb.G6));
            this.c.getEditText().u(getThemedColor(pqb.k6), getThemedColor(pqb.l6), getThemedColor(pqb.p7));
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            mu3 mu3Var = this.c.a;
            mu3Var.requestFocus();
            gl.F3(mu3Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        yo5 yo5Var = this.O;
        if (yo5Var != null) {
            yo5Var.f = bundle.getString("path");
        }
        String string = bundle.getString("nameTextView");
        if (string != null) {
            su3 su3Var = this.c;
            if (su3Var != null) {
                su3Var.setText(string);
            } else {
                this.P = string;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        yo5 yo5Var = this.O;
        if (yo5Var != null && (str = yo5Var.f) != null) {
            bundle.putString("path", str);
        }
        su3 su3Var = this.c;
        if (su3Var != null) {
            String obj = su3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    @Override // xo5
    public final boolean x() {
        return false;
    }

    @Override // xo5
    public final void S() {
    }
}
