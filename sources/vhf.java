// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vhf extends FrameLayout implements tue {
    public final wue a;
    public final wf0 b;
    public final yg0 c;
    public final kpa d;
    public final ImageView e;
    public final nd0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public vhf(Context context, wue wueVar) {
        super(context);
        this.r = zhf.w0;
        this.x = true;
        this.a = wueVar;
        this.s = ave.u0(ave.s6, wueVar);
        this.w = ave.u0(ave.h6, wueVar);
        this.f = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        wf0Var.setRoundRadius(pm.M(24.0f));
        boolean z = rf6.a0;
        addView(wf0Var, g2i.d(48, 48.0f, (z ? 5 : 3) | 48, z ? 0.0f : 11.0f, 11.0f, z ? 11.0f : 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context, (byte) 6);
        this.c = yg0Var;
        ws7.i(yg0Var);
        bwe.W(yg0Var, ave.A6, wueVar);
        yg0Var.setTextSize(17);
        yg0Var.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z2 = rf6.a0;
        addView(yg0Var, g2i.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? 28.0f : 72.0f, 14.5f, z2 ? 72.0f : 28.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        this.d = kpaVar;
        kpaVar.setTextSize(14);
        kpaVar.setGravity((rf6.a0 ? 5 : 3) | 48);
        boolean z3 = rf6.a0;
        addView(kpaVar, g2i.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 28.0f : 72.0f, 37.5f, z3 ? 72.0f : 28.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.g6, wueVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = rf6.a0;
        addView(imageView, g2i.d(-2, -2.0f, (z4 ? 5 : 3) | 16, z4 ? 0.0f : 16.0f, 0.0f, z4 ? 16.0f : 0.0f, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        iqb iqbVar;
        s8d s8dVar;
        t9d t9dVar;
        wf0 wf0Var = this.b;
        kpa kpaVar = this.d;
        yg0 yg0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            yg0Var.k("");
            kpaVar.l("", false);
            wf0Var.setImageDrawable(null);
            return;
        }
        this.h = str;
        if (tLObject instanceof s8d) {
            s8dVar = (s8d) tLObject;
            iqbVar = null;
        } else if (tLObject instanceof iqb) {
            iqbVar = (iqb) tLObject;
            s8dVar = null;
        } else {
            iqbVar = null;
            s8dVar = null;
        }
        nd0 nd0Var = this.f;
        if (s8dVar != null) {
            nd0Var.p(s8dVar);
        } else if (iqbVar != null) {
            nd0Var.o(iqbVar);
        } else {
            nd0Var.j(this.n, "#", null, null);
        }
        yg0Var.k(s8dVar != null ? iif.r(s8dVar) : iqbVar.title);
        if (this.h != null) {
            kpaVar.setTextColor(this.s);
            kpaVar.l(this.h, false);
            if (wf0Var != null) {
                wf0Var.g(s8dVar, nd0Var);
            }
        } else if (s8dVar != null) {
            if (s8dVar.bot) {
                kpaVar.setTextColor(this.s);
                if (s8dVar.bot_chat_history) {
                    kpaVar.l(rf6.M0(2131752889, null), false);
                } else {
                    kpaVar.l(rf6.M0(2131752890, null), false);
                }
            } else {
                long j = s8dVar.id;
                int i = this.r;
                if (j == zhf.h(i).e() || (((t9dVar = s8dVar.status) != null && t9dVar.expires > ConnectionsManager.getInstance(i).getCurrentTime()) || gg7.w1(i).f0.containsKey(Long.valueOf(s8dVar.id)))) {
                    kpaVar.setTextColor(this.w);
                    kpaVar.l(rf6.M0(2131747358, null), false);
                } else {
                    kpaVar.setTextColor(this.s);
                    kpaVar.l(rf6.d0(i, s8dVar, null, null), false);
                }
            }
            wf0Var.g(s8dVar, nd0Var);
        } else if (iqbVar != null) {
            kpaVar.setTextColor(this.s);
            if (!gd2.T(iqbVar) || iqbVar.megagroup) {
                int i2 = iqbVar.participants_count;
                if (i2 != 0) {
                    kpaVar.l(rf6.G(i2, "Members", new Object[0]), false);
                } else if (iqbVar.has_geo) {
                    kpaVar.l(rf6.M0(2131748248, null), false);
                } else if (gd2.t0(iqbVar)) {
                    kpaVar.l(rf6.M0(2131748244, null), false);
                } else {
                    kpaVar.l(rf6.M0(2131748247, null), false);
                }
            } else {
                int i3 = iqbVar.participants_count;
                if (i3 != 0) {
                    kpaVar.l(rf6.G(i3, "Subscribers", new Object[0]), false);
                } else if (gd2.t0(iqbVar)) {
                    kpaVar.l(rf6.M0(2131752247, null), false);
                } else {
                    kpaVar.l(rf6.M0(2131752258, null), false);
                }
            }
            wf0Var.g(iqbVar, nd0Var);
        } else {
            wf0Var.setImageDrawable(nd0Var);
        }
        wf0Var.setRoundRadius(pm.M((iqbVar == null || !iqbVar.forum) ? 24.0f : 14.0f));
        ImageView imageView = this.e;
        if (imageView.getVisibility() != 0) {
            imageView.getVisibility();
        } else {
            imageView.setVisibility(8);
            imageView.setImageResource(0);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(70.0f), TLObject.FLAG_30));
    }

    public void setCurrentId(int i) {
        this.n = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    @Override // tue
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            wue wueVar = this.a;
            if (this.x) {
                this.s = ave.u0(ave.s6, wueVar);
                this.w = ave.u0(ave.h6, wueVar);
            }
            kpa kpaVar = this.d;
            if (kpaVar != null) {
                int textColor = kpaVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    kpaVar.setTextColor(i2);
                } else {
                    if (textColor != i3 || i3 == (i = this.s)) {
                        return;
                    }
                    kpaVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
