// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuffColorFilter;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class y04 extends vy0 implements zu7 {
    public static Pattern L1;
    public int A1;
    public int B1;
    public final gn C1;
    public final j04 D1;
    public int E1;
    public boolean F1;
    public long G1;
    public ValueAnimator H1;
    public boolean I1;
    public PorterDuffColorFilter J1;
    public int K1;
    public LongSparseArray h1;
    public final e i1;
    public final q82 j1;
    public final k04 k1;
    public final q04 l1;
    public final ex m1;
    public o04 n1;
    public final View o1;
    public final FrameLayout p1;
    public final TextView q1;
    public final TextView r1;
    public final ps8 s1;
    public final gb5 t1;
    public final z17 u1;
    public final bk2 v1;
    public o8 w1;
    public final boolean x1;
    public boolean y1;
    public float z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y04(e eVar, Context context, iwb iwbVar, ArrayList arrayList) {
        super(1, r4, context, false);
        iwb resourceProvider = (eVar == null || eVar.getResourceProvider() == null) ? iwbVar : eVar.getResourceProvider();
        this.A1 = -1;
        this.B1 = -1;
        this.D1 = new j04(this);
        this.E1 = -1;
        this.F1 = false;
        this.I1 = true;
        this.i1 = eVar;
        G();
        if (arrayList != null) {
            this.x1 = arrayList.size() > 1;
        }
        this.k1 = new k04(this, this.a, arrayList);
        float M = bm.M(32.0f);
        float M2 = bm.M(3.5f);
        int i = nwb.Di;
        this.v1 = new bk2(M, M2, nwb.w0(i, this.H0));
        q04 q04Var = new q04(this, context);
        this.l1 = q04Var;
        this.b = q04Var;
        this.j1 = new q82(context, (byte) 8);
        ex exVar = new ex(this, context, this.H0);
        this.m1 = exVar;
        this.C1 = new gn(0.0f, exVar, 0L, 1250L, t63.i);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, bm.m, i2, 0);
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        this.b.setWillNotDraw(false);
        exVar.setWillNotDraw(false);
        exVar.setSelectorRadius(bm.M(6.0f));
        lxb.l(exVar, 20, nwb.i6, resourceProvider);
        exVar.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(this.x1 ? 8.0f : 68.0f));
        gb5 gb5Var = new gb5(8);
        this.t1 = gb5Var;
        exVar.setLayoutManager(gb5Var);
        byte b = 4;
        exVar.i(new js(this, b));
        exVar.j(new qq2(this, (byte) 9));
        e82 e82Var = new e82(this, arrayList, eVar, resourceProvider);
        exVar.setOnItemClickListener(e82Var);
        exVar.setOnItemLongClickListener(new n92((Object) this, (Object) context, (byte) 29));
        exVar.setOnTouchListener(new h8(this, e82Var, b));
        gb5Var.j1(false);
        gb5Var.O = new m04(this);
        this.u1 = new z17(exVar, gb5Var);
        this.b.addView(exVar, k1f.e(-1, -1, 51));
        View view = new View(context);
        this.o1 = view;
        lxb.h(nwb.V5, null, view);
        this.b.addView(view, k1f.a(-1.0f, 1.0f / bm.p, 80));
        view.setTranslationY(-bm.M(68.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.p1 = frameLayout;
        lxb.h(nwb.h5, this.H0, frameLayout);
        this.b.addView(frameLayout, k1f.e(-1, 68, 87));
        TextView textView = new TextView(context);
        this.q1 = textView;
        textView.setVisibility(8);
        pg0 e = ewb.e(nwb.w0(i, this.H0), 24.0f);
        hxb M3 = lxb.M(i);
        hxb e2 = lxb.e(i);
        iwb iwbVar2 = this.H0;
        textView.setBackground(e);
        lxb.j(textView, e, M3, e2, iwbVar2);
        lxb.X(textView, nwb.Hi, this.H0);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        w7f.b(textView, 0.02f, 1.2f);
        TextView l = js8.l(frameLayout, textView, k1f.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f), context);
        this.r1 = l;
        l.setVisibility(8);
        int i3 = nwb.q7;
        pg0 Y = nwb.Y(nwb.w0(i3, this.H0) & 268435455, 0, 0);
        hxb g = lxb.g(i3, 15);
        iwb iwbVar3 = this.H0;
        l.setBackground(Y);
        lxb.j(l, Y, null, g, iwbVar3);
        lxb.X(l, i3, this.H0);
        l.setTypeface(bm.o());
        l.setGravity(17);
        l.setClickable(true);
        frameLayout.addView(l, k1f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 19.0f));
        ps8 ps8Var = new ps8(this.H0, context, false);
        this.s1 = ps8Var;
        ps8Var.b(kh6.M0(2131743453, null), new kh3(this, (byte) 6), false);
        ps8Var.setIcon(R.raw.unlock_icon);
        ps8Var.w.setClickable(true);
        frameLayout.addView(ps8Var, k1f.d(-1, 48.0f, 80, 12.0f, 10.0f, 12.0f, 10.0f));
    }

    public static void z0(final e eVar, TLObject tLObject, final boolean z, final zq2 zq2Var, final ux3 ux3Var) {
        int currentAccount;
        final View fragmentView;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = njc.t0;
            fragmentView = null;
        } else {
            currentAccount = eVar.getCurrentAccount();
            fragmentView = eVar.getFragmentView();
        }
        final int i = currentAccount;
        if (tLObject != null) {
            final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = tLObject instanceof TLRPC.TL_messages_stickerSet ? (TLRPC.TL_messages_stickerSet) tLObject : null;
            if (tL_messages_stickerSet != null) {
                stickerSet = tL_messages_stickerSet.set;
            } else if (tLObject instanceof TLRPC.StickerSet) {
                stickerSet = (TLRPC.StickerSet) tLObject;
            }
            final TLRPC.StickerSet stickerSet2 = stickerSet;
            if (stickerSet2 != null) {
                Runnable runnable = (Runnable) dy6.d0(i).U.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (zq2Var != null) {
                        zq2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_messages_installStickerSet.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_installStickerSet, new RequestDelegate() { // from class: h04
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final zq2 zq2Var2 = zq2Var;
                        final ux3 ux3Var2 = ux3Var;
                        bm.f3(new Runnable() { // from class: f04
                            @Override // java.lang.Runnable
                            public final void run() {
                                TLObject tLObject3 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                int i3 = stickerSet4.masks ? 1 : stickerSet4.emojis ? 5 : 0;
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                zq2 zq2Var3 = zq2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject4 = tL_messages_stickerSet2;
                                            e41.g(eVar3, new xbb(context, tLObject4 == null ? stickerSet4 : tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject3 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            dy6.d0(i4).D1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject3);
                                        }
                                        if (zq2Var3 != null) {
                                            zq2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), kh6.M0(2131751063, null), 0).show();
                                        if (zq2Var3 != null) {
                                            zq2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (zq2Var3 != null) {
                                        zq2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    mf4.g(e, true);
                                }
                                dy6.d0(i4).d1(i3, false, true, false, new gm3(ux3Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    public final void C0() {
        e eVar = this.i1;
        if (eVar != null) {
            new ys8(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).t0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void D0() {
        final byte b;
        TLRPC.StickerSet stickerSet;
        if (this.p1 == null) {
            return;
        }
        k04 k04Var = this.k1;
        ArrayList arrayList = k04Var.b == null ? new ArrayList() : new ArrayList(k04Var.b);
        final byte b2 = 0;
        int i = 0;
        while (true) {
            b = 1;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) == null) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        dy6 d0 = dy6.d0(this.a);
        final ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i2);
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null) {
                if (d0.D0(stickerSet.id, true)) {
                    arrayList2.add(tL_messages_stickerSet);
                } else {
                    arrayList3.add(tL_messages_stickerSet);
                }
            }
        }
        final ArrayList arrayList4 = new ArrayList(arrayList3);
        boolean z = k04Var.a != null && arrayList.size() == k04Var.a.size();
        if (!this.I1 && z && this.H1 == null) {
            this.H1 = ValueAnimator.ofFloat(this.z1, 1.0f);
            this.b.getY();
            this.H1.addUpdateListener(new eq1(this, (byte) 23));
            this.H1.setDuration(250L);
            this.H1.setInterpolator(t63.h);
            this.H1.start();
        }
        this.I1 = z;
        ex exVar = this.m1;
        if (!z) {
            exVar.setAlpha(0.0f);
        } else if (this.E1 >= 0) {
            int K0 = this.t1.K0();
            int E = this.n1.E(this.E1);
            if (Math.abs(K0 - E) > 54) {
                int i3 = K0 < E ? 0 : 1;
                z17 z17Var = this.u1;
                z17Var.b = i3;
                z17Var.n(E, (bm.q.y / 2) - bm.M(170.0f), false, false);
            } else {
                exVar.C0(E);
            }
            this.A1 = this.n1.E(this.E1);
            o04 o04Var = this.n1;
            int i4 = this.E1;
            y04 y04Var = o04Var.c;
            boolean z2 = y04Var.y1;
            k04 k04Var2 = y04Var.k1;
            int i5 = z2 ? 2 : 1;
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = k04Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (k04Var2.c.length > 1) {
                    size = Math.min(y04Var.t1.J << 1, size);
                }
                if (i6 == i4) {
                    i5 = i5 + size + 1;
                    break;
                } else {
                    i5 += size + 2;
                    i6++;
                }
            }
            this.B1 = i5;
            this.C1.e(true, 1.0f);
            exVar.invalidate();
            this.E1 = -1;
        }
        boolean z3 = this.I1;
        ps8 ps8Var = this.s1;
        TextView textView = this.q1;
        TextView textView2 = this.r1;
        if (!z3 || this.x1) {
            ps8Var.setVisibility(8);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            F0(false);
            return;
        }
        ps8Var.setVisibility(4);
        if (arrayList4.size() > 0) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            if (arrayList4.size() == 1) {
                textView.setText(kh6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
            } else {
                textView.setText(kh6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
            }
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: g04
                public final /* synthetic */ y04 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r15v3, types: [boolean[], java.io.Serializable] */
                /* JADX WARN: Type inference failed for: r7v8, types: [int[], java.io.Serializable] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                    int i7;
                    boolean z4;
                    byte b3 = b2;
                    y04 y04Var2 = this.b;
                    int i8 = 0;
                    boolean z5 = true;
                    switch (b3) {
                        case 0:
                            ArrayList arrayList5 = arrayList4;
                            int size2 = arrayList5.size();
                            int[] iArr = new int[2];
                            while (i8 < arrayList5.size()) {
                                y04.z0(y04Var2.i1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new zq2(y04Var2, iArr, size2, arrayList5) : null, null);
                                i8++;
                            }
                            y04Var2.A0(true);
                            if (size2 <= 1) {
                                y04Var2.dismiss();
                                break;
                            }
                            break;
                        default:
                            y04Var2.dismiss();
                            e eVar = y04Var2.i1;
                            ArrayList arrayList6 = arrayList4;
                            if (eVar != null) {
                                dy6 d02 = dy6.d0(eVar.getCurrentAccount());
                                Context context = eVar.getContext();
                                ArrayList[] arrayListArr2 = d02.H;
                                if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) k10.g(1, arrayList6)) != null) {
                                    TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                                    int i9 = stickerSet2.masks ? 1 : stickerSet2.emojis ? 5 : 0;
                                    for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                                        ((TLRPC.TL_messages_stickerSet) arrayList6.get(i10)).set.archived = false;
                                    }
                                    ?? r7 = new int[arrayList6.size()];
                                    int i11 = 0;
                                    while (i11 < arrayListArr2[i9].size()) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayListArr2[i9].get(i11);
                                        int i12 = i8;
                                        while (true) {
                                            if (i12 < arrayList6.size()) {
                                                i7 = i8;
                                                z4 = z5;
                                                if (tL_messages_stickerSet3.set.id == ((TLRPC.TL_messages_stickerSet) arrayList6.get(i12)).set.id) {
                                                    r7[i12] = i11;
                                                    arrayListArr2[i9].remove(i11);
                                                    d02.J.l(tL_messages_stickerSet3.set.id);
                                                    d02.K.l(tL_messages_stickerSet3.set.id);
                                                    d02.O.remove(tL_messages_stickerSet3.set.short_name);
                                                } else {
                                                    i12++;
                                                    i8 = i7;
                                                    z5 = z4;
                                                }
                                            } else {
                                                i7 = i8;
                                                z4 = z5;
                                            }
                                        }
                                        i11++;
                                        i8 = i7;
                                        z5 = z4;
                                    }
                                    boolean z6 = i8;
                                    int i13 = z5;
                                    ArrayList arrayList7 = arrayListArr2[i9];
                                    int i14 = d02.Z[i9];
                                    long[] jArr = d02.Y;
                                    int i15 = i9;
                                    long s = dy6.s(arrayList7);
                                    jArr[i15] = s;
                                    d02.N1(i15, i14, s, arrayList7);
                                    dv7 notificationCenter = d02.getNotificationCenter();
                                    Object[] objArr = new Object[2];
                                    objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                    objArr[i13] = Boolean.TRUE;
                                    notificationCenter.k(63, objArr);
                                    for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                        d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                    }
                                    xbb xbbVar = new xbb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                    ?? r15 = new boolean[i13];
                                    c41 c41Var = new c41(null, context, z6);
                                    c41Var.b = new bj6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                    c41Var.c = new cw2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                    xbbVar.setButton(c41Var);
                                    for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                        d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new l66(c41Var, (byte) 24));
                                    }
                                    e41.g(eVar, xbbVar, 2750).j();
                                }
                            } else {
                                int i18 = 0;
                                while (i18 < arrayList6.size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                    Context context2 = y04Var2.getContext();
                                    boolean z7 = i18 == 0;
                                    if (tL_messages_stickerSet4 != null) {
                                        dy6.d0(njc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                    }
                                    i18++;
                                }
                            }
                            y04Var2.A0(false);
                            break;
                    }
                }
            });
            F0(true);
            return;
        }
        if (arrayList2.size() <= 0) {
            textView.setVisibility(8);
            textView2.setVisibility(8);
            F0(false);
            return;
        }
        textView.setVisibility(8);
        textView2.setVisibility(0);
        if (arrayList2.size() == 1) {
            textView2.setText(kh6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
        } else {
            textView2.setText(kh6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
        }
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: g04
            public final /* synthetic */ y04 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r15v3, types: [boolean[], java.io.Serializable] */
            /* JADX WARN: Type inference failed for: r7v8, types: [int[], java.io.Serializable] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                int i7;
                boolean z4;
                byte b3 = b;
                y04 y04Var2 = this.b;
                int i8 = 0;
                boolean z5 = true;
                switch (b3) {
                    case 0:
                        ArrayList arrayList5 = arrayList2;
                        int size2 = arrayList5.size();
                        int[] iArr = new int[2];
                        while (i8 < arrayList5.size()) {
                            y04.z0(y04Var2.i1, (TLObject) arrayList5.get(i8), size2 == 1, size2 > 1 ? new zq2(y04Var2, iArr, size2, arrayList5) : null, null);
                            i8++;
                        }
                        y04Var2.A0(true);
                        if (size2 <= 1) {
                            y04Var2.dismiss();
                            break;
                        }
                        break;
                    default:
                        y04Var2.dismiss();
                        e eVar = y04Var2.i1;
                        ArrayList arrayList6 = arrayList2;
                        if (eVar != null) {
                            dy6 d02 = dy6.d0(eVar.getCurrentAccount());
                            Context context = eVar.getContext();
                            ArrayList[] arrayListArr2 = d02.H;
                            if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) k10.g(1, arrayList6)) != null) {
                                TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                                int i9 = stickerSet2.masks ? 1 : stickerSet2.emojis ? 5 : 0;
                                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                                    ((TLRPC.TL_messages_stickerSet) arrayList6.get(i10)).set.archived = false;
                                }
                                ?? r7 = new int[arrayList6.size()];
                                int i11 = 0;
                                while (i11 < arrayListArr2[i9].size()) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayListArr2[i9].get(i11);
                                    int i12 = i8;
                                    while (true) {
                                        if (i12 < arrayList6.size()) {
                                            i7 = i8;
                                            z4 = z5;
                                            if (tL_messages_stickerSet3.set.id == ((TLRPC.TL_messages_stickerSet) arrayList6.get(i12)).set.id) {
                                                r7[i12] = i11;
                                                arrayListArr2[i9].remove(i11);
                                                d02.J.l(tL_messages_stickerSet3.set.id);
                                                d02.K.l(tL_messages_stickerSet3.set.id);
                                                d02.O.remove(tL_messages_stickerSet3.set.short_name);
                                            } else {
                                                i12++;
                                                i8 = i7;
                                                z5 = z4;
                                            }
                                        } else {
                                            i7 = i8;
                                            z4 = z5;
                                        }
                                    }
                                    i11++;
                                    i8 = i7;
                                    z5 = z4;
                                }
                                boolean z6 = i8;
                                int i13 = z5;
                                ArrayList arrayList7 = arrayListArr2[i9];
                                int i14 = d02.Z[i9];
                                long[] jArr = d02.Y;
                                int i15 = i9;
                                long s = dy6.s(arrayList7);
                                jArr[i15] = s;
                                d02.N1(i15, i14, s, arrayList7);
                                dv7 notificationCenter = d02.getNotificationCenter();
                                Object[] objArr = new Object[2];
                                objArr[z6 ? 1 : 0] = Integer.valueOf(i15);
                                objArr[i13] = Boolean.TRUE;
                                notificationCenter.k(63, objArr);
                                for (int i16 = z6 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                    d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                }
                                xbb xbbVar = new xbb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar.getResourceProvider());
                                ?? r15 = new boolean[i13];
                                c41 c41Var = new c41(null, context, z6);
                                c41Var.b = new bj6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                c41Var.c = new cw2(d02, (boolean[]) r15, arrayList6, context, eVar, i15);
                                xbbVar.setButton(c41Var);
                                for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                    d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new l66(c41Var, (byte) 24));
                                }
                                e41.g(eVar, xbbVar, 2750).j();
                            }
                        } else {
                            int i18 = 0;
                            while (i18 < arrayList6.size()) {
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                Context context2 = y04Var2.getContext();
                                boolean z7 = i18 == 0;
                                if (tL_messages_stickerSet4 != null) {
                                    dy6.d0(njc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z7, null, true);
                                }
                                i18++;
                            }
                        }
                        y04Var2.A0(false);
                        break;
                }
            }
        });
        F0(true);
    }

    public final void E0(boolean z) {
        boolean z2 = bm.B(nwb.w0(nwb.h5, this.H0)) > 0.721f;
        boolean z3 = bm.B(nwb.v(nwb.w0(nwb.s8, this.H0), 855638016)) > 0.721f;
        if (!z) {
            z2 = z3;
        }
        bm.o3(this, z2);
    }

    public final void F0(boolean z) {
        boolean z2 = !this.F1 && z;
        float M = this.r1.getVisibility() == 0 ? bm.M(19.0f) : 0;
        boolean z3 = this.x1;
        ex exVar = this.m1;
        FrameLayout frameLayout = this.p1;
        View view = this.o1;
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator duration = frameLayout.animate().translationY(z ? M : bm.M(16.0f)).alpha(z ? 1.0f : 0.0f).setDuration(250L);
            t63 t63Var = t63.h;
            duration.setInterpolator(t63Var).start();
            view.animate().translationY(z ? -(bm.M(68.0f) - M) : 0.0f).alpha(z ? 1.0f : 0.0f).setDuration(250L).setInterpolator(t63Var).start();
            ViewPropertyAnimator animate = exVar.animate();
            if (!z3 && !z) {
                f = bm.M(68.0f) - M;
            }
            animate.translationY(f).setDuration(250L).setInterpolator(t63Var).start();
        } else {
            frameLayout.setAlpha(z ? 1.0f : 0.0f);
            frameLayout.setTranslationY(z ? M : bm.M(16.0f));
            view.setAlpha(z ? 1.0f : 0.0f);
            view.setTranslationY(z ? -(bm.M(68.0f) - M) : 0.0f);
            if (!z3 && !z) {
                f = bm.M(68.0f) - M;
            }
            exVar.setTranslationY(f);
        }
        this.F1 = z;
    }

    @Override // vy0
    public final int L() {
        ex exVar = this.m1;
        int measuredHeight = (exVar == null ? 0 : exVar.getMeasuredHeight()) - y0();
        ViewGroup viewGroup = this.b;
        return bm.M(8.0f) + measuredHeight + (viewGroup != null ? viewGroup.getPaddingTop() : 0) + bm.n;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        u04 u04Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i != dv7.z0) {
            return;
        }
        int i3 = 0;
        while (true) {
            ex exVar = this.m1;
            if (i3 >= exVar.getChildCount()) {
                D0();
                return;
            }
            View childAt = exVar.getChildAt(i3);
            if ((childAt instanceof u04) && (tL_messages_stickerSet = (u04Var = (u04) childAt).r) != null && tL_messages_stickerSet.set != null) {
                u04Var.a(dy6.d0(this.a).D0(u04Var.r.set.id, true), true);
            }
            i3++;
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public void dismiss() {
        q04 q04Var = this.l1;
        if (q04Var != null && q04Var.x) {
            q04Var.x = false;
            q04Var.invalidate();
        }
        super.dismiss();
        k04 k04Var = this.k1;
        if (k04Var != null) {
            dv7.f(k04Var.d).n(k04Var, dv7.D0);
        }
        dv7.e().k(dv7.m1, 4);
    }

    @Override // vy0
    public final void l0() {
        Boolean bool;
        try {
            super.l0();
            bk2 bk2Var = this.v1;
            if (bk2Var != null) {
                bk2Var.b(nwb.w0(nwb.Di, this.H0));
            }
            q04 q04Var = this.l1;
            if (q04Var != null && (bool = q04Var.c) != null) {
                E0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.a).b(this, dv7.z0);
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        if (yy2.e().E) {
            yy2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.a).n(this, dv7.z0);
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        TLRPC.StickerSet stickerSet;
        super.show();
        o04 o04Var = new o04(this);
        this.n1 = o04Var;
        this.m1.setAdapter(o04Var);
        byte b = 0;
        dv7.e().k(dv7.l1, 4);
        k04 k04Var = this.k1;
        if (!k04Var.e) {
            k04Var.e = true;
            y04 y04Var = k04Var.f;
            int i = k04Var.d;
            k04Var.b = new ArrayList(k04Var.a.size());
            k04Var.c = new ArrayList[k04Var.a.size()];
            dv7.f(i).b(k04Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < k04Var.c.length) {
                    TLRPC.TL_messages_stickerSet m0 = dy6.d0(i).m0((TLRPC.InputStickerSet) k04Var.a.get(i2), null, false, false, new xx1((Object) k04Var, (Object) zArr, (byte) 17));
                    if (k04Var.c.length != 1 || m0 == null || (stickerSet = m0.set) == null || stickerSet.emojis) {
                        k04Var.b.add(m0);
                        k04Var.a(i2, m0);
                        i2++;
                    } else {
                        bm.f3(new v04(k04Var, b));
                        Context context = y04Var.getContext();
                        e eVar = y04Var.i1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) k04Var.a.get(i2);
                        e eVar2 = y04Var.i1;
                        new fdb(context, eVar, inputStickerSet, null, eVar2 instanceof kw1 ? ((kw1) eVar2).a0 : null, y04Var.H0).show();
                    }
                } else {
                    y04 y04Var2 = k04Var.h;
                    y04Var2.D0();
                    ex exVar = y04Var2.m1;
                    if (exVar != null && exVar.getAdapter() != null) {
                        exVar.getAdapter().f();
                    }
                }
            }
        }
        D0();
        e eVar3 = this.i1;
        dy6.d0(eVar3 == null ? njc.t0 : eVar3.getCurrentAccount()).D(5);
    }

    public final int y0() {
        if (this.b == null) {
            return 0;
        }
        ex exVar = this.m1;
        if (exVar == null || exVar.getChildCount() < 1) {
            return this.b.getPaddingTop();
        }
        View childAt = exVar.getChildAt(0);
        q82 q82Var = this.j1;
        return childAt != q82Var ? this.b.getPaddingTop() : q82Var.getBottom() + ((int) exVar.getY());
    }

    public void A0(boolean z) {
    }

    public void B0() {
    }
}
