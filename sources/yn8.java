// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Path;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yn8 extends LinearLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final g94 d;
    public final wn8 e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ PremiumPreviewFragment n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn8(PremiumPreviewFragment premiumPreviewFragment, Context context) {
        super(context);
        this.n = premiumPreviewFragment;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        boolean z = premiumPreviewFragment.k0;
        int i = z ? jq7.E2 : jq7.T2;
        addView(frameLayout, f2i.r(i, i, 1));
        g94 g94Var = new g94(this, context, premiumPreviewFragment.l0 ? 1 : 0, z ? 1 : 0, context);
        this.d = g94Var;
        frameLayout.addView(g94Var, f2i.c(-1.0f, -1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        addView(textView, f2i.q(-2, -2, 0.0f, 1, 16, z ? 8 : 20, 16, 0));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setLineSpacing(pm.M(2.0f), 1.0f);
        textView2.setGravity(1);
        addView(textView2, f2i.q(-1, -2, 0.0f, 1, 16, 7, 16, 0));
        wn8 wn8Var = new wn8(this, context);
        this.e = wn8Var;
        wn8Var.setOverScrollMode(2);
        wn8Var.setLayoutManager(new h66());
        wn8Var.setAdapter(new st((Object) this, (Object) context, (byte) 23));
        wn8Var.setOnItemClickListener(new ah4(this, (byte) 24));
        wn8Var.setSelectorTransformer(new ew0(this, new Path(), new float[8], (byte) 2));
        setClipChildren(false);
        setClipToPadding(false);
        addView(wn8Var, f2i.k(12.0f, 16.0f, 12.0f, 4.0f, -1, -2));
        a();
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00c0, code lost:
    
        if (j$.util.Objects.equals(r5, (r7 == null || (r7 = r7.transaction) == null) ? null : r7.replaceAll("^(.*?)(?:\\.\\.\\d*|)$", "$1")) != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x00cc, code lost:
    
        r2.clear();
        r1.f = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x00ca, code lost:
    
        if (r5.a.months == 12) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        long j;
        PremiumPreviewFragment premiumPreviewFragment = this.n;
        ArrayList arrayList = premiumPreviewFragment.d;
        arrayList.clear();
        premiumPreviewFragment.e = -1;
        premiumPreviewFragment.f = null;
        if (premiumPreviewFragment.getMediaDataController().H != null) {
            ArrayList<apc> arrayList2 = premiumPreviewFragment.getMediaDataController().H.period_options;
            int size = arrayList2.size();
            int i = 0;
            j = 0;
            while (i < size) {
                apc apcVar = arrayList2.get(i);
                i++;
                apc apcVar2 = apcVar;
                if (premiumPreviewFragment.getUserConfig().p() && !apcVar2.can_purchase_upgrade && !apcVar2.current) {
                }
                ao8 ao8Var = new ao8(apcVar2);
                arrayList.add(ao8Var);
                if (premiumPreviewFragment.n0 && apcVar2.months == 12) {
                    premiumPreviewFragment.e = arrayList.size() - 1;
                }
                if (apcVar2.current) {
                    premiumPreviewFragment.f = ao8Var;
                }
                if (i21.b() && ao8Var.i() > j) {
                    j = ao8Var.i();
                }
            }
        } else {
            j = 0;
        }
        if (i21.b() && premiumPreviewFragment.getUserConfig().p()) {
            arrayList.clear();
            premiumPreviewFragment.f = null;
        } else {
            if (!i21.b() && premiumPreviewFragment.f != null) {
                String str = vj0.h().e;
                apc apcVar3 = premiumPreviewFragment.f.a;
            }
            ao8 ao8Var2 = premiumPreviewFragment.f;
            if (ao8Var2 != null) {
            }
        }
        if (i21.b()) {
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj = arrayList.get(i2);
                i2++;
                ((ao8) obj).e = j;
            }
        } else if (vj0.h().j() && vj0.l != null) {
            int size3 = arrayList.size();
            boolean z = false;
            int i3 = 0;
            long j2 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                ao8 ao8Var3 = (ao8) obj2;
                ao8Var3.f = vj0.l;
                if (ao8Var3.i() > j2) {
                    j2 = ao8Var3.i();
                }
                ao8Var3.a();
                if (ao8Var3.g != null) {
                    z = true;
                }
            }
            if (z) {
                int i4 = 0;
                while (i4 < arrayList.size()) {
                    ao8 ao8Var4 = (ao8) arrayList.get(i4);
                    ao8Var4.a();
                    if (ao8Var4.g == null) {
                        arrayList.remove(i4);
                        i4--;
                    }
                    i4++;
                }
            }
            int size4 = arrayList.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj3 = arrayList.get(i5);
                i5++;
                ((ao8) obj3).e = j2;
            }
        }
        if (premiumPreviewFragment.e == -1) {
            int i6 = 0;
            while (true) {
                if (i6 >= arrayList.size()) {
                    break;
                }
                if (((ao8) arrayList.get(i6)).a.months == 12) {
                    premiumPreviewFragment.e = i6;
                    break;
                }
                i6++;
            }
            if (premiumPreviewFragment.e == -1) {
                premiumPreviewFragment.e = 0;
            }
        }
        premiumPreviewFragment.G0(false);
        this.e.getAdapter().f();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        boolean z2;
        wn8 wn8Var;
        PremiumPreviewFragment premiumPreviewFragment = this.n;
        boolean z3 = premiumPreviewFragment.k0;
        TextView textView = this.a;
        TextView textView2 = this.b;
        if (!z3) {
            textView.setText(md6.M0(premiumPreviewFragment.t0 ? 2131743579 : 2131743582, null));
            textView2.setText(pm.X2(md6.M0((premiumPreviewFragment.getUserConfig().p() || premiumPreviewFragment.t0) ? 2131743580 : 2131743578, null)));
        } else if (z3) {
            textView.setText(md6.M0(premiumPreviewFragment.t0 ? 2131743579 : 2131743603, null));
            textView2.setText(pm.X2(md6.M0((premiumPreviewFragment.getUserConfig().p() || premiumPreviewFragment.t0) ? 2131743601 : 2131743598, null)));
        }
        textView2.getLayoutParams().width = Math.min(pm.q.x - pm.M(42.0f), yh5.a(textView2.getText(), textView2.getPaint()));
        if (!premiumPreviewFragment.t0) {
            boolean z4 = i21.a;
            if (premiumPreviewFragment.d.size() > 1) {
                z = false;
                z2 = this.f;
                wn8Var = this.e;
                if (z2 || !z) {
                    wn8Var.setVisibility(z ? 8 : 0);
                    this.f = true;
                } else if (wn8Var.getVisibility() == 0 && z && this.h == z) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
                    byte b = 5;
                    duration.addUpdateListener(new vl(this, wn8Var, duration, b));
                    duration.addListener(new t38((Object) this, (Object) wn8Var, b));
                    duration.setInterpolator(q33.f);
                    duration.start();
                }
                this.h = !z;
            }
        }
        z = true;
        z2 = this.f;
        wn8Var = this.e;
        if (z2) {
        }
        wn8Var.setVisibility(z ? 8 : 0);
        this.f = true;
        this.h = !z;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }
}
