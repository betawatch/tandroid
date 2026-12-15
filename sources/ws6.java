// default package

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ws6 extends e implements jsa, bp4, nv7 {
    public boolean E;
    public boolean F;
    public int G;
    public c8 H;
    public c8 I;
    public c8 J;
    public aq6 K;
    public final p55[] L;
    public int M;
    public FrameLayout N;
    public o61 O;
    public on0 P;
    public View Q;
    public pg7 R;
    public vs6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public isa b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public iva s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public ws6(Bundle bundle, isa isaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new p55[2];
        this.M = -1;
        this.b = isaVar;
    }

    @Override // bp4
    public final List F() {
        Activity parentActivity = getParentActivity();
        tr3 tr3Var = fma.m;
        return Arrays.asList(new ap4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new rs6(this, (byte) 1)));
    }

    @Override // jsa
    public final void R() {
        isa isaVar;
        vs6 vs6Var = this.S;
        if (vs6Var != null && (isaVar = this.b) != null) {
            vs6Var.setNewMediaCounts(isaVar.c);
        }
        g0();
    }

    public final void c0() {
        if (this.S == null) {
            return;
        }
        int i = 0;
        int M = this.K != null ? bm.M(72.0f) : 0;
        vs6 vs6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = qsa.y2;
        vs6Var.m1(oh0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - bm.M(6.666f), oh0.g(this.mSystemInsets.b), oh0.g(this.mSystemInsets.d + M), this.mSystemInsets.d + M);
        if (this.Q != null) {
            int topPanelShift = this.S.getTopPanelShift() + bm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            if (this.Q.getLayoutParams().height != topPanelShift) {
                this.Q.getLayoutParams().height = topPanelShift;
                this.Q.requestLayout();
            }
        }
        View view = this.navigationBarFadeView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i2 = this.mSystemInsets.d;
            layoutParams.height = i2 + M;
            View view2 = this.navigationBarFadeView;
            if (i2 < bm.M(40.0f) && M <= 0) {
                i = 8;
            }
            view2.setVisibility(i);
            this.navigationBarFadeView.requestLayout();
        }
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (this.S.y0()) {
            return super.canBeginSlide();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        oh0 oh0Var;
        int i;
        setHasOwnBackground(true);
        final byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ny5(this, (byte) 8));
        s86 s86Var = new s86((byte) 4, context, this);
        this.fragmentView = s86Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().F1().b && getMessagesController().F1().e()) {
            this.T = 11;
        }
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        vs6 vs6Var = new vs6(this, context, this.e, this.b, this.c, this.d, this.T, this, new us6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = vs6Var;
        vs6Var.setOnTopPanelShiftChanged(new rs6(this, b));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        s86Var.addView(this.S, h3f.c(-1.0f, -1));
        final byte b2 = 3;
        if (e0()) {
            iva a = this.simpleActionBar.D().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(hi6.M0(2131754834, null));
            this.s.Y(false, false);
            c8 e = this.s.e(8, R.drawable.msg_zoomin, hi6.M0(2131748368, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: ss6
                public final /* synthetic */ ws6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ufb ufbVar;
                    ufb ufbVar2;
                    ufb ufbVar3;
                    ufb ufbVar4;
                    int i2;
                    byte b3 = b;
                    gy0 gy0Var = gy0.E;
                    ws6 ws6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean T1 = ws6Var.S.T1(null, null);
                            if (T1 != null) {
                                ws6Var.i0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = ws6Var.S.U1(null, null);
                            if (U1 != null) {
                                ws6Var.i0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = ws6Var.E;
                            if (z && !ws6Var.F) {
                                gy0Var.a();
                                c8 c8Var = ws6Var.x;
                                int i3 = -ws6Var.G;
                                ws6Var.G = i3;
                                bm.D3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = ws6Var.x;
                                boolean z2 = !z;
                                ws6Var.E = z2;
                                c8Var2.setChecked(z2);
                                vs6 vs6Var2 = ws6Var.S;
                                boolean z3 = ws6Var.E;
                                boolean z4 = ws6Var.F;
                                yqa yqaVar = vs6Var2.f0;
                                if (yqaVar != null && (ufbVar2 = yqaVar.s) != null) {
                                    ufbVar2.n = z3;
                                    ufbVar2.o = z4;
                                    ufbVar2.d(true);
                                }
                                jpa jpaVar = vs6Var2.h0;
                                if (jpaVar != null && (ufbVar = jpaVar.s) != null) {
                                    ufbVar.n = z3;
                                    ufbVar.o = z4;
                                    ufbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = ws6Var.F;
                            if (z5 && !ws6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = ws6Var.y;
                                int i4 = -ws6Var.G;
                                ws6Var.G = i4;
                                bm.D3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = ws6Var.y;
                                boolean z6 = !z5;
                                ws6Var.F = z6;
                                c8Var4.setChecked(z6);
                                vs6 vs6Var3 = ws6Var.S;
                                boolean z7 = ws6Var.E;
                                boolean z8 = ws6Var.F;
                                yqa yqaVar2 = vs6Var3.f0;
                                if (yqaVar2 != null && (ufbVar4 = yqaVar2.s) != null) {
                                    ufbVar4.n = z7;
                                    ufbVar4.o = z8;
                                    ufbVar4.d(true);
                                }
                                jpa jpaVar2 = vs6Var3.h0;
                                if (jpaVar2 != null && (ufbVar3 = jpaVar2.s) != null) {
                                    ufbVar3.n = z7;
                                    ufbVar3.o = z8;
                                    ufbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            ws6 ws6Var2 = this.b;
                            pg7 pg7Var = ws6Var2.R;
                            if (pg7Var != null) {
                                pg7Var.run();
                                ws6Var2.R = null;
                            }
                            e41.e();
                            boolean z9 = ws6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (ws6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < ws6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((ab7) ws6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            ws6Var2.S.F(false);
                            if (z9) {
                                ws6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                ws6Var2.getMessagesController().O1().q0(ws6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                ws6Var2.R = new pg7((Object) ws6Var2, (Object) arrayList, z9, (byte) 28);
                                gb5 gb5Var = new gb5(ws6Var2, zArr2, arrayList, zArr, (byte) 23);
                                (z9 ? m41.b0(ws6Var2).L(R.raw.contact_check, hi6.G(i2, "StorySavedTitle", new Object[0]), hi6.M0(2131744041, null), hi6.M0(2131743445, null), gb5Var).j() : m41.b0(ws6Var2).J(R.raw.chats_archived, hi6.G(i2, "StoryArchived", new Object[0]), hi6.M0(2131743445, null), 5000, false, gb5Var).j()).w = new no6((Object) ws6Var2, (Object) zArr2, (byte) 3);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e2 = this.s.e(9, R.drawable.msg_zoomout, hi6.M0(2131748367, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: ss6
                public final /* synthetic */ ws6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ufb ufbVar;
                    ufb ufbVar2;
                    ufb ufbVar3;
                    ufb ufbVar4;
                    int i2;
                    byte b3 = r2;
                    gy0 gy0Var = gy0.E;
                    ws6 ws6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean T1 = ws6Var.S.T1(null, null);
                            if (T1 != null) {
                                ws6Var.i0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = ws6Var.S.U1(null, null);
                            if (U1 != null) {
                                ws6Var.i0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = ws6Var.E;
                            if (z && !ws6Var.F) {
                                gy0Var.a();
                                c8 c8Var = ws6Var.x;
                                int i3 = -ws6Var.G;
                                ws6Var.G = i3;
                                bm.D3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = ws6Var.x;
                                boolean z2 = !z;
                                ws6Var.E = z2;
                                c8Var2.setChecked(z2);
                                vs6 vs6Var2 = ws6Var.S;
                                boolean z3 = ws6Var.E;
                                boolean z4 = ws6Var.F;
                                yqa yqaVar = vs6Var2.f0;
                                if (yqaVar != null && (ufbVar2 = yqaVar.s) != null) {
                                    ufbVar2.n = z3;
                                    ufbVar2.o = z4;
                                    ufbVar2.d(true);
                                }
                                jpa jpaVar = vs6Var2.h0;
                                if (jpaVar != null && (ufbVar = jpaVar.s) != null) {
                                    ufbVar.n = z3;
                                    ufbVar.o = z4;
                                    ufbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = ws6Var.F;
                            if (z5 && !ws6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = ws6Var.y;
                                int i4 = -ws6Var.G;
                                ws6Var.G = i4;
                                bm.D3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = ws6Var.y;
                                boolean z6 = !z5;
                                ws6Var.F = z6;
                                c8Var4.setChecked(z6);
                                vs6 vs6Var3 = ws6Var.S;
                                boolean z7 = ws6Var.E;
                                boolean z8 = ws6Var.F;
                                yqa yqaVar2 = vs6Var3.f0;
                                if (yqaVar2 != null && (ufbVar4 = yqaVar2.s) != null) {
                                    ufbVar4.n = z7;
                                    ufbVar4.o = z8;
                                    ufbVar4.d(true);
                                }
                                jpa jpaVar2 = vs6Var3.h0;
                                if (jpaVar2 != null && (ufbVar3 = jpaVar2.s) != null) {
                                    ufbVar3.n = z7;
                                    ufbVar3.o = z8;
                                    ufbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            ws6 ws6Var2 = this.b;
                            pg7 pg7Var = ws6Var2.R;
                            if (pg7Var != null) {
                                pg7Var.run();
                                ws6Var2.R = null;
                            }
                            e41.e();
                            boolean z9 = ws6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (ws6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < ws6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((ab7) ws6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            ws6Var2.S.F(false);
                            if (z9) {
                                ws6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                ws6Var2.getMessagesController().O1().q0(ws6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                ws6Var2.R = new pg7((Object) ws6Var2, (Object) arrayList, z9, (byte) 28);
                                gb5 gb5Var = new gb5(ws6Var2, zArr2, arrayList, zArr, (byte) 23);
                                (z9 ? m41.b0(ws6Var2).L(R.raw.contact_check, hi6.G(i2, "StorySavedTitle", new Object[0]), hi6.M0(2131744041, null), hi6.M0(2131743445, null), gb5Var).j() : m41.b0(ws6Var2).J(R.raw.chats_archived, hi6.G(i2, "StoryArchived", new Object[0]), hi6.M0(2131743445, null), 5000, false, gb5Var).j()).w = new no6((Object) ws6Var2, (Object) zArr2, (byte) 3);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e3 = this.s.e(10, R.drawable.msg_calendar2, hi6.M0(2131752617, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            iva ivaVar = this.s;
            c8 d = ivaVar.d(6, 0, null, hi6.M0(2131748371, null), true, true, ivaVar.n0);
            this.x = d;
            d.setChecked(this.E);
            final byte b3 = 2;
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: ss6
                public final /* synthetic */ ws6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ufb ufbVar;
                    ufb ufbVar2;
                    ufb ufbVar3;
                    ufb ufbVar4;
                    int i2;
                    byte b32 = b3;
                    gy0 gy0Var = gy0.E;
                    ws6 ws6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean T1 = ws6Var.S.T1(null, null);
                            if (T1 != null) {
                                ws6Var.i0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = ws6Var.S.U1(null, null);
                            if (U1 != null) {
                                ws6Var.i0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = ws6Var.E;
                            if (z && !ws6Var.F) {
                                gy0Var.a();
                                c8 c8Var = ws6Var.x;
                                int i3 = -ws6Var.G;
                                ws6Var.G = i3;
                                bm.D3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = ws6Var.x;
                                boolean z2 = !z;
                                ws6Var.E = z2;
                                c8Var2.setChecked(z2);
                                vs6 vs6Var2 = ws6Var.S;
                                boolean z3 = ws6Var.E;
                                boolean z4 = ws6Var.F;
                                yqa yqaVar = vs6Var2.f0;
                                if (yqaVar != null && (ufbVar2 = yqaVar.s) != null) {
                                    ufbVar2.n = z3;
                                    ufbVar2.o = z4;
                                    ufbVar2.d(true);
                                }
                                jpa jpaVar = vs6Var2.h0;
                                if (jpaVar != null && (ufbVar = jpaVar.s) != null) {
                                    ufbVar.n = z3;
                                    ufbVar.o = z4;
                                    ufbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = ws6Var.F;
                            if (z5 && !ws6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = ws6Var.y;
                                int i4 = -ws6Var.G;
                                ws6Var.G = i4;
                                bm.D3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = ws6Var.y;
                                boolean z6 = !z5;
                                ws6Var.F = z6;
                                c8Var4.setChecked(z6);
                                vs6 vs6Var3 = ws6Var.S;
                                boolean z7 = ws6Var.E;
                                boolean z8 = ws6Var.F;
                                yqa yqaVar2 = vs6Var3.f0;
                                if (yqaVar2 != null && (ufbVar4 = yqaVar2.s) != null) {
                                    ufbVar4.n = z7;
                                    ufbVar4.o = z8;
                                    ufbVar4.d(true);
                                }
                                jpa jpaVar2 = vs6Var3.h0;
                                if (jpaVar2 != null && (ufbVar3 = jpaVar2.s) != null) {
                                    ufbVar3.n = z7;
                                    ufbVar3.o = z8;
                                    ufbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            ws6 ws6Var2 = this.b;
                            pg7 pg7Var = ws6Var2.R;
                            if (pg7Var != null) {
                                pg7Var.run();
                                ws6Var2.R = null;
                            }
                            e41.e();
                            boolean z9 = ws6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (ws6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < ws6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((ab7) ws6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            ws6Var2.S.F(false);
                            if (z9) {
                                ws6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                ws6Var2.getMessagesController().O1().q0(ws6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                ws6Var2.R = new pg7((Object) ws6Var2, (Object) arrayList, z9, (byte) 28);
                                gb5 gb5Var = new gb5(ws6Var2, zArr2, arrayList, zArr, (byte) 23);
                                (z9 ? m41.b0(ws6Var2).L(R.raw.contact_check, hi6.G(i2, "StorySavedTitle", new Object[0]), hi6.M0(2131744041, null), hi6.M0(2131743445, null), gb5Var).j() : m41.b0(ws6Var2).J(R.raw.chats_archived, hi6.G(i2, "StoryArchived", new Object[0]), hi6.M0(2131743445, null), 5000, false, gb5Var).j()).w = new no6((Object) ws6Var2, (Object) zArr2, (byte) 3);
                                break;
                            }
                            break;
                    }
                }
            });
            iva ivaVar2 = this.s;
            c8 d2 = ivaVar2.d(7, 0, null, hi6.M0(2131748370, null), true, true, ivaVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: ss6
                public final /* synthetic */ ws6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ufb ufbVar;
                    ufb ufbVar2;
                    ufb ufbVar3;
                    ufb ufbVar4;
                    int i2;
                    byte b32 = b2;
                    gy0 gy0Var = gy0.E;
                    ws6 ws6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean T1 = ws6Var.S.T1(null, null);
                            if (T1 != null) {
                                ws6Var.i0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = ws6Var.S.U1(null, null);
                            if (U1 != null) {
                                ws6Var.i0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = ws6Var.E;
                            if (z && !ws6Var.F) {
                                gy0Var.a();
                                c8 c8Var = ws6Var.x;
                                int i3 = -ws6Var.G;
                                ws6Var.G = i3;
                                bm.D3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = ws6Var.x;
                                boolean z2 = !z;
                                ws6Var.E = z2;
                                c8Var2.setChecked(z2);
                                vs6 vs6Var2 = ws6Var.S;
                                boolean z3 = ws6Var.E;
                                boolean z4 = ws6Var.F;
                                yqa yqaVar = vs6Var2.f0;
                                if (yqaVar != null && (ufbVar2 = yqaVar.s) != null) {
                                    ufbVar2.n = z3;
                                    ufbVar2.o = z4;
                                    ufbVar2.d(true);
                                }
                                jpa jpaVar = vs6Var2.h0;
                                if (jpaVar != null && (ufbVar = jpaVar.s) != null) {
                                    ufbVar.n = z3;
                                    ufbVar.o = z4;
                                    ufbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = ws6Var.F;
                            if (z5 && !ws6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = ws6Var.y;
                                int i4 = -ws6Var.G;
                                ws6Var.G = i4;
                                bm.D3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = ws6Var.y;
                                boolean z6 = !z5;
                                ws6Var.F = z6;
                                c8Var4.setChecked(z6);
                                vs6 vs6Var3 = ws6Var.S;
                                boolean z7 = ws6Var.E;
                                boolean z8 = ws6Var.F;
                                yqa yqaVar2 = vs6Var3.f0;
                                if (yqaVar2 != null && (ufbVar4 = yqaVar2.s) != null) {
                                    ufbVar4.n = z7;
                                    ufbVar4.o = z8;
                                    ufbVar4.d(true);
                                }
                                jpa jpaVar2 = vs6Var3.h0;
                                if (jpaVar2 != null && (ufbVar3 = jpaVar2.s) != null) {
                                    ufbVar3.n = z7;
                                    ufbVar3.o = z8;
                                    ufbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            ws6 ws6Var2 = this.b;
                            pg7 pg7Var = ws6Var2.R;
                            if (pg7Var != null) {
                                pg7Var.run();
                                ws6Var2.R = null;
                            }
                            e41.e();
                            boolean z9 = ws6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (ws6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < ws6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((ab7) ws6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            ws6Var2.S.F(false);
                            if (z9) {
                                ws6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                ws6Var2.getMessagesController().O1().q0(ws6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                ws6Var2.R = new pg7((Object) ws6Var2, (Object) arrayList, z9, (byte) 28);
                                gb5 gb5Var = new gb5(ws6Var2, zArr2, arrayList, zArr, (byte) 23);
                                (z9 ? m41.b0(ws6Var2).L(R.raw.contact_check, hi6.G(i2, "StorySavedTitle", new Object[0]), hi6.M0(2131744041, null), hi6.M0(2131743445, null), gb5Var).j() : m41.b0(ws6Var2).J(R.raw.chats_archived, hi6.G(i2, "StoryArchived", new Object[0]), hi6.M0(2131743445, null), 5000, false, gb5Var).j()).w = new no6((Object) ws6Var2, (Object) zArr2, (byte) 3);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        p55[] p55VarArr = this.L;
        if (i2 == 1) {
            aq6 aq6Var = new aq6(context, getResourceProvider());
            this.K = aq6Var;
            aq6Var.setClipChildren(false);
            this.K.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
            p55VarArr[0] = p55.c(context, getResourceProvider(), o55.S, 2131746293);
            p55VarArr[1] = p55.c(context, getResourceProvider(), o55.T, 2131746269);
            for (int i3 = 0; i3 < p55VarArr.length; i3++) {
                p55VarArr[i3].setOnClickListener(new w0(this, i3, (byte) 12));
                this.K.addView(p55VarArr[i3]);
                this.K.j(p55VarArr[i3], true, false);
            }
            oh0Var = baseSimpleGlass;
            rm0 c = oh0Var.c.c(this.K, q4e.g(getResourceProvider()), false);
            ct8.s(c, bm.M(28.0f), 7.666f);
            this.K.setBackground(c);
            s86Var.addView(this.K, h3f.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(bm.M(16.0f), bm.M(8.0f), bm.M(16.0f), bm.M(8.0f));
            o61 o61Var = new o61(getResourceProvider(), context, true);
            this.O = o61Var;
            o61Var.i(hi6.M0(2131745549, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            final byte b4 = 4;
            this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ss6
                public final /* synthetic */ ws6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ufb ufbVar;
                    ufb ufbVar2;
                    ufb ufbVar3;
                    ufb ufbVar4;
                    int i22;
                    byte b32 = b4;
                    gy0 gy0Var = gy0.E;
                    ws6 ws6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean T1 = ws6Var.S.T1(null, null);
                            if (T1 != null) {
                                ws6Var.i0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = ws6Var.S.U1(null, null);
                            if (U1 != null) {
                                ws6Var.i0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = ws6Var.E;
                            if (z && !ws6Var.F) {
                                gy0Var.a();
                                c8 c8Var = ws6Var.x;
                                int i32 = -ws6Var.G;
                                ws6Var.G = i32;
                                bm.D3(i32, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = ws6Var.x;
                                boolean z2 = !z;
                                ws6Var.E = z2;
                                c8Var2.setChecked(z2);
                                vs6 vs6Var2 = ws6Var.S;
                                boolean z3 = ws6Var.E;
                                boolean z4 = ws6Var.F;
                                yqa yqaVar = vs6Var2.f0;
                                if (yqaVar != null && (ufbVar2 = yqaVar.s) != null) {
                                    ufbVar2.n = z3;
                                    ufbVar2.o = z4;
                                    ufbVar2.d(true);
                                }
                                jpa jpaVar = vs6Var2.h0;
                                if (jpaVar != null && (ufbVar = jpaVar.s) != null) {
                                    ufbVar.n = z3;
                                    ufbVar.o = z4;
                                    ufbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = ws6Var.F;
                            if (z5 && !ws6Var.E) {
                                gy0Var.a();
                                c8 c8Var3 = ws6Var.y;
                                int i4 = -ws6Var.G;
                                ws6Var.G = i4;
                                bm.D3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = ws6Var.y;
                                boolean z6 = !z5;
                                ws6Var.F = z6;
                                c8Var4.setChecked(z6);
                                vs6 vs6Var3 = ws6Var.S;
                                boolean z7 = ws6Var.E;
                                boolean z8 = ws6Var.F;
                                yqa yqaVar2 = vs6Var3.f0;
                                if (yqaVar2 != null && (ufbVar4 = yqaVar2.s) != null) {
                                    ufbVar4.n = z7;
                                    ufbVar4.o = z8;
                                    ufbVar4.d(true);
                                }
                                jpa jpaVar2 = vs6Var3.h0;
                                if (jpaVar2 != null && (ufbVar3 = jpaVar2.s) != null) {
                                    ufbVar3.n = z7;
                                    ufbVar3.o = z8;
                                    ufbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            ws6 ws6Var2 = this.b;
                            pg7 pg7Var = ws6Var2.R;
                            if (pg7Var != null) {
                                pg7Var.run();
                                ws6Var2.R = null;
                            }
                            e41.e();
                            boolean z9 = ws6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (ws6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < ws6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((ab7) ws6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            ws6Var2.S.F(false);
                            if (z9) {
                                ws6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                ws6Var2.getMessagesController().O1().q0(ws6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                ws6Var2.R = new pg7((Object) ws6Var2, (Object) arrayList, z9, (byte) 28);
                                gb5 gb5Var = new gb5(ws6Var2, zArr2, arrayList, zArr, (byte) 23);
                                (z9 ? m41.b0(ws6Var2).L(R.raw.contact_check, hi6.G(i22, "StorySavedTitle", new Object[0]), hi6.M0(2131744041, null), hi6.M0(2131743445, null), gb5Var).j() : m41.b0(ws6Var2).J(R.raw.chats_archived, hi6.G(i22, "StoryArchived", new Object[0]), hi6.M0(2131743445, null), 5000, false, gb5Var).j()).w = new no6((Object) ws6Var2, (Object) zArr2, (byte) 3);
                                break;
                            }
                            break;
                    }
                }
            });
            this.N.addView(this.O, h3f.c(56.0f, -1));
            this.N.setVisibility(4);
            s86Var.addView(this.N, h3f.e(-1, 72, 80));
            this.P = new on0(0, new ts6(this, b), f73.h, 320L, false);
            setBulletinDelegate(new dz(this, (byte) 13));
        } else {
            oh0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.Q = view;
        this.S.f(view);
        View view2 = this.Q;
        view2.setBackground(oh0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(oh0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        aq6 aq6Var2 = this.K;
        s86Var.addView(view4, aq6Var2 != null ? s86Var.indexOfChild(aq6Var2) : s86Var.getChildCount(), h3f.e(-1, 0, 80));
        oh0Var.k(s86Var, this.simpleActionBar, getResourceProvider());
        oh0Var.p = new nh0(this, s86Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        h0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(hi6.H(' ', "FoundStories", i));
        }
        c0();
        g0();
        if (this.a == 1) {
            r13 = this.T != 9 ? (byte) 0 : (byte) 1;
            aq6 aq6Var3 = this.K;
            if (aq6Var3 != null && this.M != r13) {
                this.M = r13;
                aq6Var3.r(p55VarArr[r13], false);
            }
        }
        return s86Var;
    }

    public final void d0() {
        if (this.K == null) {
            return;
        }
        float f = this.P.e;
        float M = bm.M(72.0f) + this.mSystemInsets.d;
        this.K.setTranslationY((M * f) + (-r2));
        float f2 = 1.0f - f;
        this.K.setAlpha(f2);
        this.K.setVisibility(f < 1.0f ? 0 : 4);
        this.N.setTranslationY((M * f2) + (-this.mSystemInsets.d));
        this.N.setAlpha(f);
        this.N.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            vs6 vs6Var = this.S;
            if (vs6Var != null) {
                vs6Var.setUserInfo(userFull);
            }
        }
    }

    public final boolean e0() {
        int i = this.a;
        return i == 1 || i == 2;
    }

    public final void f0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void g0() {
        int i;
        vs6 vs6Var = this.S;
        if (vs6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = vs6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = hi6.a0;
            if (closestTab == 8 || closestTab == 9) {
                c8 c8Var = this.J;
                if (c8Var != null) {
                    c8Var.setEnabled(this.S.u());
                    c8 c8Var2 = this.J;
                    c8Var2.setAlpha(c8Var2.isEnabled() ? 1.0f : 0.5f);
                }
                c8 c8Var3 = this.I;
                if (c8Var3 != null) {
                    c8Var3.setEnabled(this.S.t());
                    c8 c8Var4 = this.I;
                    c8Var4.setAlpha(c8Var4.isEnabled() ? 1.0f : 0.5f);
                }
                int Y = this.S.Y(closestTab);
                if (this.a == 3) {
                    if (Y > 0) {
                        f0(hi6.H(' ', "FoundStories", Y));
                    }
                } else if (closestTab == 8) {
                    f0(Y > 0 ? hi6.G(Y, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    f0(Y > 0 ? hi6.G(Y, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                h0(true);
                iva ivaVar = this.s;
                if (ivaVar != null) {
                    ivaVar.Y(Y > 0, true);
                }
                o61 o61Var = this.O;
                if (o61Var != null) {
                    boolean z2 = !z && this.V == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        o61Var.i(hi6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        o61Var.i(hi6.M0(2131745549, null), z2, true);
                    }
                    this.V = closestTab;
                }
                c8 c8Var5 = this.H;
                if (c8Var5 != null) {
                    boolean z3 = Y > 0;
                    c8Var5.setEnabled(z3);
                    this.H.setAlpha(z3 ? 1.0f : 0.5f);
                    return;
                }
                return;
            }
            if (closestTab == 11) {
                f0(hi6.G(getMessagesController().F1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.S.getPhotosVideosTypeFilter() == 1) {
                            f0(hi6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                            f0(hi6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            f0(hi6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        f0(hi6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        f0(hi6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        f0(hi6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        f0(hi6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        f0(hi6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        f0(hi6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        li7 L0 = lj7.s1(this.currentAccount).L0(this.e);
                        f0(hi6.G(L0 == null ? 0 : L0.b.size() + L0.c, "Channels", new Object[0]));
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        int navigationBarColor = super.getNavigationBarColor();
        return (getLastStoryViewer() == null || !getLastStoryViewer().x()) ? navigationBarColor : getLastStoryViewer().e(navigationBarColor);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.S.getThemeDescriptions());
        return arrayList;
    }

    public final void h0(boolean z) {
        String str;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            if (i == 2) {
                str = hi6.M0(2131746276, null);
            } else if (i == 1) {
                vs6 vs6Var = this.S;
                if (vs6Var != null && vs6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = hi6.M0(z2 ? 2131746276 : 2131746297, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = hi6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = hi6.M0(2131748014, null);
                } else if (si3.B(j)) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                    TLRPC.User X1 = a1 != null ? getMessagesController().X1(Long.valueOf(a1.user_id)) : null;
                    if (X1 != null) {
                        str = by2.m(0, X1.first_name, X1.last_name);
                    }
                    str = null;
                } else if (si3.D(j)) {
                    TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                    if (X12 != null) {
                        str = X12.self ? hi6.M0(2131745541, null) : by2.m(0, X12.first_name, X12.last_name);
                    }
                    str = null;
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                    if (M0 != null) {
                        str = M0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = hi6.M0(2131745049, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        bva bvaVar = this.simpleActionBar;
        if (!z) {
            bvaVar.setTitle(str2);
            return;
        }
        bvaVar.getClass();
        f73 f73Var = f73.h;
        if (bvaVar.N()) {
            bvaVar.c.f(str2, z3, 320L, f73Var);
        } else {
            bvaVar.setTitle(str2);
        }
    }

    public final void i0(boolean z, boolean z2) {
        this.J.setEnabled(z);
        this.J.animate().alpha(z ? 1.0f : 0.5f).start();
        this.I.setEnabled(z2);
        this.I.animate().alpha(z2 ? 1.0f : 0.5f).start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (!this.S.y0()) {
            return false;
        }
        vs6 vs6Var = this.S;
        return vs6Var.getSelectedTab() == vs6Var.L0.getFirstTabId();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            vs6 vs6Var = this.S;
            if (!vs6Var.F1) {
                return super.onBackPressed(z);
            }
            if (z) {
                vs6Var.F(false);
            }
        } else if (z) {
            closeSheet();
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.a = getArguments().getInt(TeXSymbolParser.TYPE_ATTR, 0);
        this.e = getArguments().getLong("dialog_id");
        this.f = getArguments().getLong("topic_id", 0L);
        this.h = getArguments().getString("hashtag", "");
        this.n = getArguments().getString("username", "");
        this.r = getArguments().getInt("storiesCount", -1);
        int i = this.a;
        this.T = getArguments().getInt("start_from", i == 2 ? 9 : i == 1 ? 8 : 0);
        getNotificationCenter().b(this, rv7.G0);
        getNotificationCenter().b(this, rv7.k5);
        getNotificationCenter().b(this, rv7.c3);
        if (si3.D(this.e) && this.f == 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e));
            if (rlc.D(X1)) {
                getMessagesController().o3(this.classGuid, X1, false);
                this.d = getMessagesController().Y1(this.e);
            }
        }
        isa isaVar = this.b;
        if (isaVar == null) {
            isaVar = new isa(this);
            this.b = isaVar;
        }
        isaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rv7.G0);
        getNotificationCenter().n(this, rv7.k5);
        getNotificationCenter().n(this, rv7.c3);
        pg7 pg7Var = this.R;
        if (pg7Var != null) {
            this.R = null;
            bm.f3(pg7Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
