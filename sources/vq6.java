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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vq6 extends e implements hqa, ho4, ut7 {
    public boolean E;
    public boolean F;
    public int G;
    public c8 H;
    public c8 I;
    public c8 J;
    public yn6 K;
    public final t35[] L;
    public int M;
    public FrameLayout N;
    public g61 O;
    public in0 P;
    public View Q;
    public we7 R;
    public uq6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public gqa b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public hta s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public vq6(Bundle bundle, gqa gqaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new t35[2];
        this.M = -1;
        this.b = gqaVar;
    }

    @Override // ho4
    public final List E() {
        Activity parentActivity = getParentActivity();
        br3 br3Var = dka.m;
        return Arrays.asList(new go4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new pq6(this, (byte) 1)));
    }

    @Override // hqa
    public final void R() {
        gqa gqaVar;
        uq6 uq6Var = this.S;
        if (uq6Var != null && (gqaVar = this.b) != null) {
            uq6Var.setNewMediaCounts(gqaVar.c);
        }
        f0();
    }

    public final void b0() {
        if (this.S == null) {
            return;
        }
        int i = 0;
        int M = this.K != null ? ul.M(72.0f) : 0;
        uq6 uq6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = oqa.y2;
        uq6Var.m1(hh0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - ul.M(6.666f), hh0.g(this.mSystemInsets.b), hh0.g(this.mSystemInsets.d + M), this.mSystemInsets.d + M);
        if (this.Q != null) {
            int topPanelShift = this.S.getTopPanelShift() + ul.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            if (i2 < ul.M(40.0f) && M <= 0) {
                i = 8;
            }
            view2.setVisibility(i);
            this.navigationBarFadeView.requestLayout();
        }
        c0();
    }

    public final void c0() {
        if (this.K == null) {
            return;
        }
        float f = this.P.e;
        float M = ul.M(72.0f) + this.mSystemInsets.d;
        this.K.setTranslationY((M * f) + (-r2));
        float f2 = 1.0f - f;
        this.K.setAlpha(f2);
        this.K.setVisibility(f < 1.0f ? 0 : 4);
        this.N.setTranslationY((M * f2) + (-this.mSystemInsets.d));
        this.N.setAlpha(f);
        this.N.setVisibility(f > 0.0f ? 0 : 4);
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
        hh0 hh0Var;
        int i;
        setHasOwnBackground(true);
        final byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new je0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 8));
        p66 p66Var = new p66((byte) 4, context, this);
        this.fragmentView = p66Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().F1().b && getMessagesController().F1().e()) {
            this.T = 11;
        }
        hh0 baseSimpleGlass = getBaseSimpleGlass();
        uq6 uq6Var = new uq6(this, context, this.e, this.b, this.c, this.d, this.T, this, new tq6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = uq6Var;
        uq6Var.setOnTopPanelShiftChanged(new pq6(this, b));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        p66Var.addView(this.S, n0f.c(-1.0f, -1));
        final byte b2 = 3;
        if (d0()) {
            hta a = this.simpleActionBar.D().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(fg6.M0(2131754834, null));
            this.s.Y(false, false);
            c8 e = this.s.e(8, R.drawable.msg_zoomin, fg6.M0(2131748394, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: rq6
                public final /* synthetic */ vq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    odb odbVar;
                    odb odbVar2;
                    odb odbVar3;
                    odb odbVar4;
                    int i2;
                    byte b3 = b;
                    by0 by0Var = by0.E;
                    vq6 vq6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean T1 = vq6Var.S.T1(null, null);
                            if (T1 != null) {
                                vq6Var.h0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = vq6Var.S.U1(null, null);
                            if (U1 != null) {
                                vq6Var.h0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = vq6Var.E;
                            if (z && !vq6Var.F) {
                                by0Var.a();
                                c8 c8Var = vq6Var.x;
                                int i3 = -vq6Var.G;
                                vq6Var.G = i3;
                                ul.C3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = vq6Var.x;
                                boolean z2 = !z;
                                vq6Var.E = z2;
                                c8Var2.setChecked(z2);
                                uq6 uq6Var2 = vq6Var.S;
                                boolean z3 = vq6Var.E;
                                boolean z4 = vq6Var.F;
                                yoa yoaVar = uq6Var2.f0;
                                if (yoaVar != null && (odbVar2 = yoaVar.s) != null) {
                                    odbVar2.n = z3;
                                    odbVar2.o = z4;
                                    odbVar2.d(true);
                                }
                                jna jnaVar = uq6Var2.h0;
                                if (jnaVar != null && (odbVar = jnaVar.s) != null) {
                                    odbVar.n = z3;
                                    odbVar.o = z4;
                                    odbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = vq6Var.F;
                            if (z5 && !vq6Var.E) {
                                by0Var.a();
                                c8 c8Var3 = vq6Var.y;
                                int i4 = -vq6Var.G;
                                vq6Var.G = i4;
                                ul.C3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = vq6Var.y;
                                boolean z6 = !z5;
                                vq6Var.F = z6;
                                c8Var4.setChecked(z6);
                                uq6 uq6Var3 = vq6Var.S;
                                boolean z7 = vq6Var.E;
                                boolean z8 = vq6Var.F;
                                yoa yoaVar2 = uq6Var3.f0;
                                if (yoaVar2 != null && (odbVar4 = yoaVar2.s) != null) {
                                    odbVar4.n = z7;
                                    odbVar4.o = z8;
                                    odbVar4.d(true);
                                }
                                jna jnaVar2 = uq6Var3.h0;
                                if (jnaVar2 != null && (odbVar3 = jnaVar2.s) != null) {
                                    odbVar3.n = z7;
                                    odbVar3.o = z8;
                                    odbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            vq6 vq6Var2 = this.b;
                            we7 we7Var = vq6Var2.R;
                            if (we7Var != null) {
                                we7Var.run();
                                vq6Var2.R = null;
                            }
                            z31.e();
                            byte b4 = 0;
                            boolean z9 = vq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (vq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < vq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((k97) vq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            vq6Var2.S.F(false);
                            if (z9) {
                                vq6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                vq6Var2.getMessagesController().O1().q0(vq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                vq6Var2.R = new we7((Object) vq6Var2, (Object) arrayList, z9, (byte) 28);
                                oa5 oa5Var = new oa5(vq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? h41.b0(vq6Var2).L(R.raw.contact_check, fg6.G(i2, "StorySavedTitle", new Object[0]), fg6.M0(2131744080, null), fg6.M0(2131743484, null), oa5Var).j() : h41.b0(vq6Var2).J(R.raw.chats_archived, fg6.G(i2, "StoryArchived", new Object[0]), fg6.M0(2131743484, null), 5000, false, oa5Var).j()).w = new qq6(vq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e2 = this.s.e(9, R.drawable.msg_zoomout, fg6.M0(2131748393, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: rq6
                public final /* synthetic */ vq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    odb odbVar;
                    odb odbVar2;
                    odb odbVar3;
                    odb odbVar4;
                    int i2;
                    byte b3 = r2;
                    by0 by0Var = by0.E;
                    vq6 vq6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean T1 = vq6Var.S.T1(null, null);
                            if (T1 != null) {
                                vq6Var.h0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = vq6Var.S.U1(null, null);
                            if (U1 != null) {
                                vq6Var.h0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = vq6Var.E;
                            if (z && !vq6Var.F) {
                                by0Var.a();
                                c8 c8Var = vq6Var.x;
                                int i3 = -vq6Var.G;
                                vq6Var.G = i3;
                                ul.C3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = vq6Var.x;
                                boolean z2 = !z;
                                vq6Var.E = z2;
                                c8Var2.setChecked(z2);
                                uq6 uq6Var2 = vq6Var.S;
                                boolean z3 = vq6Var.E;
                                boolean z4 = vq6Var.F;
                                yoa yoaVar = uq6Var2.f0;
                                if (yoaVar != null && (odbVar2 = yoaVar.s) != null) {
                                    odbVar2.n = z3;
                                    odbVar2.o = z4;
                                    odbVar2.d(true);
                                }
                                jna jnaVar = uq6Var2.h0;
                                if (jnaVar != null && (odbVar = jnaVar.s) != null) {
                                    odbVar.n = z3;
                                    odbVar.o = z4;
                                    odbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = vq6Var.F;
                            if (z5 && !vq6Var.E) {
                                by0Var.a();
                                c8 c8Var3 = vq6Var.y;
                                int i4 = -vq6Var.G;
                                vq6Var.G = i4;
                                ul.C3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = vq6Var.y;
                                boolean z6 = !z5;
                                vq6Var.F = z6;
                                c8Var4.setChecked(z6);
                                uq6 uq6Var3 = vq6Var.S;
                                boolean z7 = vq6Var.E;
                                boolean z8 = vq6Var.F;
                                yoa yoaVar2 = uq6Var3.f0;
                                if (yoaVar2 != null && (odbVar4 = yoaVar2.s) != null) {
                                    odbVar4.n = z7;
                                    odbVar4.o = z8;
                                    odbVar4.d(true);
                                }
                                jna jnaVar2 = uq6Var3.h0;
                                if (jnaVar2 != null && (odbVar3 = jnaVar2.s) != null) {
                                    odbVar3.n = z7;
                                    odbVar3.o = z8;
                                    odbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            vq6 vq6Var2 = this.b;
                            we7 we7Var = vq6Var2.R;
                            if (we7Var != null) {
                                we7Var.run();
                                vq6Var2.R = null;
                            }
                            z31.e();
                            byte b4 = 0;
                            boolean z9 = vq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (vq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < vq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((k97) vq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            vq6Var2.S.F(false);
                            if (z9) {
                                vq6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                vq6Var2.getMessagesController().O1().q0(vq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                vq6Var2.R = new we7((Object) vq6Var2, (Object) arrayList, z9, (byte) 28);
                                oa5 oa5Var = new oa5(vq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? h41.b0(vq6Var2).L(R.raw.contact_check, fg6.G(i2, "StorySavedTitle", new Object[0]), fg6.M0(2131744080, null), fg6.M0(2131743484, null), oa5Var).j() : h41.b0(vq6Var2).J(R.raw.chats_archived, fg6.G(i2, "StoryArchived", new Object[0]), fg6.M0(2131743484, null), 5000, false, oa5Var).j()).w = new qq6(vq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e3 = this.s.e(10, R.drawable.msg_calendar2, fg6.M0(2131752616, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            hta htaVar = this.s;
            c8 d = htaVar.d(6, 0, null, fg6.M0(2131748397, null), true, true, htaVar.n0);
            this.x = d;
            d.setChecked(this.E);
            final byte b3 = 2;
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: rq6
                public final /* synthetic */ vq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    odb odbVar;
                    odb odbVar2;
                    odb odbVar3;
                    odb odbVar4;
                    int i2;
                    byte b32 = b3;
                    by0 by0Var = by0.E;
                    vq6 vq6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean T1 = vq6Var.S.T1(null, null);
                            if (T1 != null) {
                                vq6Var.h0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = vq6Var.S.U1(null, null);
                            if (U1 != null) {
                                vq6Var.h0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = vq6Var.E;
                            if (z && !vq6Var.F) {
                                by0Var.a();
                                c8 c8Var = vq6Var.x;
                                int i3 = -vq6Var.G;
                                vq6Var.G = i3;
                                ul.C3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = vq6Var.x;
                                boolean z2 = !z;
                                vq6Var.E = z2;
                                c8Var2.setChecked(z2);
                                uq6 uq6Var2 = vq6Var.S;
                                boolean z3 = vq6Var.E;
                                boolean z4 = vq6Var.F;
                                yoa yoaVar = uq6Var2.f0;
                                if (yoaVar != null && (odbVar2 = yoaVar.s) != null) {
                                    odbVar2.n = z3;
                                    odbVar2.o = z4;
                                    odbVar2.d(true);
                                }
                                jna jnaVar = uq6Var2.h0;
                                if (jnaVar != null && (odbVar = jnaVar.s) != null) {
                                    odbVar.n = z3;
                                    odbVar.o = z4;
                                    odbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = vq6Var.F;
                            if (z5 && !vq6Var.E) {
                                by0Var.a();
                                c8 c8Var3 = vq6Var.y;
                                int i4 = -vq6Var.G;
                                vq6Var.G = i4;
                                ul.C3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = vq6Var.y;
                                boolean z6 = !z5;
                                vq6Var.F = z6;
                                c8Var4.setChecked(z6);
                                uq6 uq6Var3 = vq6Var.S;
                                boolean z7 = vq6Var.E;
                                boolean z8 = vq6Var.F;
                                yoa yoaVar2 = uq6Var3.f0;
                                if (yoaVar2 != null && (odbVar4 = yoaVar2.s) != null) {
                                    odbVar4.n = z7;
                                    odbVar4.o = z8;
                                    odbVar4.d(true);
                                }
                                jna jnaVar2 = uq6Var3.h0;
                                if (jnaVar2 != null && (odbVar3 = jnaVar2.s) != null) {
                                    odbVar3.n = z7;
                                    odbVar3.o = z8;
                                    odbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            vq6 vq6Var2 = this.b;
                            we7 we7Var = vq6Var2.R;
                            if (we7Var != null) {
                                we7Var.run();
                                vq6Var2.R = null;
                            }
                            z31.e();
                            byte b4 = 0;
                            boolean z9 = vq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (vq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < vq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((k97) vq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            vq6Var2.S.F(false);
                            if (z9) {
                                vq6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                vq6Var2.getMessagesController().O1().q0(vq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                vq6Var2.R = new we7((Object) vq6Var2, (Object) arrayList, z9, (byte) 28);
                                oa5 oa5Var = new oa5(vq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? h41.b0(vq6Var2).L(R.raw.contact_check, fg6.G(i2, "StorySavedTitle", new Object[0]), fg6.M0(2131744080, null), fg6.M0(2131743484, null), oa5Var).j() : h41.b0(vq6Var2).J(R.raw.chats_archived, fg6.G(i2, "StoryArchived", new Object[0]), fg6.M0(2131743484, null), 5000, false, oa5Var).j()).w = new qq6(vq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            hta htaVar2 = this.s;
            c8 d2 = htaVar2.d(7, 0, null, fg6.M0(2131748396, null), true, true, htaVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: rq6
                public final /* synthetic */ vq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    odb odbVar;
                    odb odbVar2;
                    odb odbVar3;
                    odb odbVar4;
                    int i2;
                    byte b32 = b2;
                    by0 by0Var = by0.E;
                    vq6 vq6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean T1 = vq6Var.S.T1(null, null);
                            if (T1 != null) {
                                vq6Var.h0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = vq6Var.S.U1(null, null);
                            if (U1 != null) {
                                vq6Var.h0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = vq6Var.E;
                            if (z && !vq6Var.F) {
                                by0Var.a();
                                c8 c8Var = vq6Var.x;
                                int i3 = -vq6Var.G;
                                vq6Var.G = i3;
                                ul.C3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = vq6Var.x;
                                boolean z2 = !z;
                                vq6Var.E = z2;
                                c8Var2.setChecked(z2);
                                uq6 uq6Var2 = vq6Var.S;
                                boolean z3 = vq6Var.E;
                                boolean z4 = vq6Var.F;
                                yoa yoaVar = uq6Var2.f0;
                                if (yoaVar != null && (odbVar2 = yoaVar.s) != null) {
                                    odbVar2.n = z3;
                                    odbVar2.o = z4;
                                    odbVar2.d(true);
                                }
                                jna jnaVar = uq6Var2.h0;
                                if (jnaVar != null && (odbVar = jnaVar.s) != null) {
                                    odbVar.n = z3;
                                    odbVar.o = z4;
                                    odbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = vq6Var.F;
                            if (z5 && !vq6Var.E) {
                                by0Var.a();
                                c8 c8Var3 = vq6Var.y;
                                int i4 = -vq6Var.G;
                                vq6Var.G = i4;
                                ul.C3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = vq6Var.y;
                                boolean z6 = !z5;
                                vq6Var.F = z6;
                                c8Var4.setChecked(z6);
                                uq6 uq6Var3 = vq6Var.S;
                                boolean z7 = vq6Var.E;
                                boolean z8 = vq6Var.F;
                                yoa yoaVar2 = uq6Var3.f0;
                                if (yoaVar2 != null && (odbVar4 = yoaVar2.s) != null) {
                                    odbVar4.n = z7;
                                    odbVar4.o = z8;
                                    odbVar4.d(true);
                                }
                                jna jnaVar2 = uq6Var3.h0;
                                if (jnaVar2 != null && (odbVar3 = jnaVar2.s) != null) {
                                    odbVar3.n = z7;
                                    odbVar3.o = z8;
                                    odbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            vq6 vq6Var2 = this.b;
                            we7 we7Var = vq6Var2.R;
                            if (we7Var != null) {
                                we7Var.run();
                                vq6Var2.R = null;
                            }
                            z31.e();
                            byte b4 = 0;
                            boolean z9 = vq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (vq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < vq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((k97) vq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            vq6Var2.S.F(false);
                            if (z9) {
                                vq6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                vq6Var2.getMessagesController().O1().q0(vq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                vq6Var2.R = new we7((Object) vq6Var2, (Object) arrayList, z9, (byte) 28);
                                oa5 oa5Var = new oa5(vq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? h41.b0(vq6Var2).L(R.raw.contact_check, fg6.G(i2, "StorySavedTitle", new Object[0]), fg6.M0(2131744080, null), fg6.M0(2131743484, null), oa5Var).j() : h41.b0(vq6Var2).J(R.raw.chats_archived, fg6.G(i2, "StoryArchived", new Object[0]), fg6.M0(2131743484, null), 5000, false, oa5Var).j()).w = new qq6(vq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        t35[] t35VarArr = this.L;
        if (i2 == 1) {
            yn6 yn6Var = new yn6(context, getResourceProvider());
            this.K = yn6Var;
            yn6Var.setClipChildren(false);
            this.K.setPadding(ul.M(12.0f), ul.M(12.0f), ul.M(12.0f), ul.M(12.0f));
            t35VarArr[0] = t35.c(context, getResourceProvider(), s35.S, 2131746326);
            t35VarArr[1] = t35.c(context, getResourceProvider(), s35.T, 2131746302);
            int i3 = 0;
            while (true) {
                byte b4 = 12;
                if (i3 >= t35VarArr.length) {
                    break;
                }
                t35VarArr[i3].setOnClickListener(new w0(this, i3, b4));
                this.K.addView(t35VarArr[i3]);
                this.K.j(t35VarArr[i3], true, false);
                i3++;
            }
            hh0Var = baseSimpleGlass;
            lm0 c = hh0Var.c.c(this.K, c2e.g(getResourceProvider()), false);
            er8.r(c, ul.M(28.0f), 7.666f);
            this.K.setBackground(c);
            p66Var.addView(this.K, n0f.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(ul.M(16.0f), ul.M(8.0f), ul.M(16.0f), ul.M(8.0f));
            g61 g61Var = new g61(getResourceProvider(), context, true);
            this.O = g61Var;
            g61Var.i(fg6.M0(2131745582, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            final byte b5 = 4;
            this.O.setOnClickListener(new View.OnClickListener(this) { // from class: rq6
                public final /* synthetic */ vq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    odb odbVar;
                    odb odbVar2;
                    odb odbVar3;
                    odb odbVar4;
                    int i22;
                    byte b32 = b5;
                    by0 by0Var = by0.E;
                    vq6 vq6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean T1 = vq6Var.S.T1(null, null);
                            if (T1 != null) {
                                vq6Var.h0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = vq6Var.S.U1(null, null);
                            if (U1 != null) {
                                vq6Var.h0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = vq6Var.E;
                            if (z && !vq6Var.F) {
                                by0Var.a();
                                c8 c8Var = vq6Var.x;
                                int i32 = -vq6Var.G;
                                vq6Var.G = i32;
                                ul.C3(i32, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = vq6Var.x;
                                boolean z2 = !z;
                                vq6Var.E = z2;
                                c8Var2.setChecked(z2);
                                uq6 uq6Var2 = vq6Var.S;
                                boolean z3 = vq6Var.E;
                                boolean z4 = vq6Var.F;
                                yoa yoaVar = uq6Var2.f0;
                                if (yoaVar != null && (odbVar2 = yoaVar.s) != null) {
                                    odbVar2.n = z3;
                                    odbVar2.o = z4;
                                    odbVar2.d(true);
                                }
                                jna jnaVar = uq6Var2.h0;
                                if (jnaVar != null && (odbVar = jnaVar.s) != null) {
                                    odbVar.n = z3;
                                    odbVar.o = z4;
                                    odbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = vq6Var.F;
                            if (z5 && !vq6Var.E) {
                                by0Var.a();
                                c8 c8Var3 = vq6Var.y;
                                int i4 = -vq6Var.G;
                                vq6Var.G = i4;
                                ul.C3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = vq6Var.y;
                                boolean z6 = !z5;
                                vq6Var.F = z6;
                                c8Var4.setChecked(z6);
                                uq6 uq6Var3 = vq6Var.S;
                                boolean z7 = vq6Var.E;
                                boolean z8 = vq6Var.F;
                                yoa yoaVar2 = uq6Var3.f0;
                                if (yoaVar2 != null && (odbVar4 = yoaVar2.s) != null) {
                                    odbVar4.n = z7;
                                    odbVar4.o = z8;
                                    odbVar4.d(true);
                                }
                                jna jnaVar2 = uq6Var3.h0;
                                if (jnaVar2 != null && (odbVar3 = jnaVar2.s) != null) {
                                    odbVar3.n = z7;
                                    odbVar3.o = z8;
                                    odbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            vq6 vq6Var2 = this.b;
                            we7 we7Var = vq6Var2.R;
                            if (we7Var != null) {
                                we7Var.run();
                                vq6Var2.R = null;
                            }
                            z31.e();
                            byte b42 = 0;
                            boolean z9 = vq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (vq6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < vq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((k97) vq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            vq6Var2.S.F(false);
                            if (z9) {
                                vq6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                vq6Var2.getMessagesController().O1().q0(vq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                vq6Var2.R = new we7((Object) vq6Var2, (Object) arrayList, z9, (byte) 28);
                                oa5 oa5Var = new oa5(vq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? h41.b0(vq6Var2).L(R.raw.contact_check, fg6.G(i22, "StorySavedTitle", new Object[0]), fg6.M0(2131744080, null), fg6.M0(2131743484, null), oa5Var).j() : h41.b0(vq6Var2).J(R.raw.chats_archived, fg6.G(i22, "StoryArchived", new Object[0]), fg6.M0(2131743484, null), 5000, false, oa5Var).j()).w = new qq6(vq6Var2, zArr2, b42);
                                break;
                            }
                            break;
                    }
                }
            });
            this.N.addView(this.O, n0f.c(56.0f, -1));
            this.N.setVisibility(4);
            p66Var.addView(this.N, n0f.e(-1, 72, 80));
            this.P = new in0(0, new sq6(this, b), n63.h, 320L, false);
            setBulletinDelegate(new yy(this, (byte) 12));
        } else {
            hh0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.Q = view;
        this.S.f(view);
        View view2 = this.Q;
        view2.setBackground(hh0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(hh0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        yn6 yn6Var2 = this.K;
        p66Var.addView(view4, yn6Var2 != null ? p66Var.indexOfChild(yn6Var2) : p66Var.getChildCount(), n0f.e(-1, 0, 80));
        hh0Var.k(p66Var, this.simpleActionBar, getResourceProvider());
        hh0Var.o = new gh0(this, p66Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        g0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(fg6.H(' ', "FoundStories", i));
        }
        b0();
        f0();
        if (this.a == 1) {
            r13 = this.T != 9 ? (byte) 0 : (byte) 1;
            yn6 yn6Var3 = this.K;
            if (yn6Var3 != null && this.M != r13) {
                this.M = r13;
                yn6Var3.r(t35VarArr[r13], false);
            }
        }
        return p66Var;
    }

    public final boolean d0() {
        int i = this.a;
        return i == 1 || i == 2;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            uq6 uq6Var = this.S;
            if (uq6Var != null) {
                uq6Var.setUserInfo(userFull);
            }
        }
    }

    public final void e0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void f0() {
        int i;
        uq6 uq6Var = this.S;
        if (uq6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = uq6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = fg6.a0;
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
                        e0(fg6.H(' ', "FoundStories", Y));
                    }
                } else if (closestTab == 8) {
                    e0(Y > 0 ? fg6.G(Y, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    e0(Y > 0 ? fg6.G(Y, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                g0(true);
                hta htaVar = this.s;
                if (htaVar != null) {
                    htaVar.Y(Y > 0, true);
                }
                g61 g61Var = this.O;
                if (g61Var != null) {
                    boolean z2 = !z && this.V == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        g61Var.i(fg6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        g61Var.i(fg6.M0(2131745582, null), z2, true);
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
                e0(fg6.G(getMessagesController().F1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.S.getPhotosVideosTypeFilter() == 1) {
                            e0(fg6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                            e0(fg6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            e0(fg6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        e0(fg6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        e0(fg6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        e0(fg6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        e0(fg6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        e0(fg6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        e0(fg6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        sg7 L0 = qh7.s1(this.currentAccount).L0(this.e);
                        e0(fg6.G(L0 == null ? 0 : L0.b.size() + L0.c, "Channels", new Object[0]));
                    }
                }
            }
        }
    }

    public final void g0(boolean z) {
        String str;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            if (i == 2) {
                str = fg6.M0(2131746309, null);
            } else if (i == 1) {
                uq6 uq6Var = this.S;
                if (uq6Var != null && uq6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = fg6.M0(z2 ? 2131746309 : 2131746330, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = fg6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = fg6.M0(2131748047, null);
                } else if (ai3.B(j)) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                    TLRPC.User X1 = a1 != null ? getMessagesController().X1(Long.valueOf(a1.user_id)) : null;
                    if (X1 != null) {
                        str = nx2.m(0, X1.first_name, X1.last_name);
                    }
                    str = null;
                } else if (ai3.D(j)) {
                    TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                    if (X12 != null) {
                        str = X12.self ? fg6.M0(2131745574, null) : nx2.m(0, X12.first_name, X12.last_name);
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
                    str = fg6.M0(2131745088, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        ata ataVar = this.simpleActionBar;
        if (!z) {
            ataVar.setTitle(str2);
            return;
        }
        ataVar.getClass();
        n63 n63Var = n63.h;
        if (ataVar.N()) {
            ataVar.c.e(str2, z3, 320L, n63Var);
        } else {
            ataVar.setTitle(str2);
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

    public final void h0(boolean z, boolean z2) {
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
        uq6 uq6Var = this.S;
        return uq6Var.getSelectedTab() == uq6Var.L0.getFirstTabId();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            uq6 uq6Var = this.S;
            if (!uq6Var.F1) {
                return super.onBackPressed(z);
            }
            if (z) {
                uq6Var.F(false);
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
        getNotificationCenter().b(this, yt7.G0);
        getNotificationCenter().b(this, yt7.k5);
        getNotificationCenter().b(this, yt7.c3);
        if (ai3.D(this.e) && this.f == 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e));
            if (ijc.D(X1)) {
                getMessagesController().o3(this.classGuid, X1, false);
                this.d = getMessagesController().Y1(this.e);
            }
        }
        gqa gqaVar = this.b;
        if (gqaVar == null) {
            gqaVar = new gqa(this);
            this.b = gqaVar;
        }
        gqaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yt7.G0);
        getNotificationCenter().n(this, yt7.k5);
        getNotificationCenter().n(this, yt7.c3);
        we7 we7Var = this.R;
        if (we7Var != null) {
            this.R = null;
            ul.e3(we7Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
