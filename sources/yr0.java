// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class yr0 extends LinearLayout implements nq5, rb9 {
    public final ave a;
    public final FrameLayout b;
    public xqc c;
    public vr0 d;
    public int e;
    public boolean f;
    public int h;
    public final ArrayList n;
    public final ScrollView r;
    public int s;
    public final GradientDrawable w;
    public int x;
    public final sb9 y;

    public yr0(Context context, ave aveVar) {
        super(context);
        this.n = new ArrayList();
        this.w = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, null);
        this.y = new sb9(this, q33.h, 320L);
        this.a = aveVar;
        setOrientation(1);
        ScrollView scrollView = new ScrollView(context);
        this.r = scrollView;
        scrollView.setClipToPadding(false);
        addView(scrollView);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        scrollView.addView(frameLayout);
        d();
    }

    @Override // nq5
    public final void a(int i) {
        if (this.s == i) {
            return;
        }
        this.s = i;
        ScrollView scrollView = this.r;
        if (scrollView.getPaddingBottom() != i) {
            scrollView.setPadding(0, 0, 0, i);
        }
        invalidate();
    }

    public final void d() {
        pm.z3(this.r, eve.u0(eve.tf, this.a));
        int i = 0;
        while (true) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size()) {
                invalidate();
                return;
            } else {
                ((wr0) arrayList.get(i)).a();
                i++;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float T0 = pm.T0(this.s);
        if (T0 > 0.0f) {
            int q1 = eve.q1(T0, eve.u0(eve.tf, this.a));
            int i = this.x;
            GradientDrawable gradientDrawable = this.w;
            if (i != q1) {
                gradientDrawable.setColors(new int[]{q1, eve.q1(0.66f, q1), im2.p(q1, 0)});
                this.x = q1;
            }
            gradientDrawable.setBounds(0, getMeasuredHeight() - this.s, getMeasuredWidth(), getMeasuredHeight());
            gradientDrawable.draw(canvas);
        }
    }

    public int getKeyboardHeight() {
        xqc xqcVar = this.c;
        if (xqcVar == null) {
            return 0;
        }
        if (this.f) {
            return this.e;
        }
        return s98.w(4.0f, this.c.rows.size() - 1, pm.M(16.0f) + (pm.M(this.h) * xqcVar.rows.size()));
    }

    @Override // rb9
    public final void h(sb9 sb9Var) {
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            g86 g86Var = (g86) it.next();
            float c = g86Var.c();
            Object obj = g86Var.a;
            float V1 = pm.V1(0.7f, 1.0f, c);
            ((xr0) obj).setAlpha(c);
            ((xr0) obj).setScaleX(V1);
            ((xr0) obj).setScaleY(V1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        if (r4 <= 0) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (r6.readByte(true) != r7.readByte(true)) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        r4 = r4 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setButtons(xqc xqcVar) {
        int objectSize;
        int objectSize2;
        xqc xqcVar2 = this.c;
        if (xqcVar != xqcVar2) {
            if (xqcVar != null && xqcVar2 != null && (objectSize = xqcVar.getObjectSize()) == (objectSize2 = xqcVar2.getObjectSize())) {
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(objectSize);
                    xqcVar.serializeToStream(nativeByteBuffer);
                    nativeByteBuffer.rewind();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(objectSize2);
                    xqcVar2.serializeToStream(nativeByteBuffer2);
                    nativeByteBuffer2.rewind();
                    while (true) {
                        if (objectSize < 8) {
                            break;
                        } else if (nativeByteBuffer.readInt64(true) != nativeByteBuffer2.readInt64(true)) {
                            break;
                        } else {
                            objectSize -= 8;
                        }
                    }
                } catch (Throwable th) {
                    o7f.i(th);
                    return;
                }
            }
            this.c = xqcVar;
            ArrayList arrayList = this.n;
            arrayList.clear();
            ScrollView scrollView = this.r;
            float scrollY = scrollView.getScrollY();
            sb9 sb9Var = this.y;
            Iterator it = sb9Var.iterator();
            while (it.hasNext()) {
                xr0 xr0Var = (xr0) ((g86) it.next()).a;
                xr0Var.setTranslationY(xr0Var.getTranslationY() - scrollY);
            }
            int i = 0;
            scrollView.scrollTo(0, 0);
            if (xqcVar == null || this.c.rows.isEmpty()) {
                sb9Var.a.m(null, true);
                return;
            }
            xr0 xr0Var2 = new xr0(getContext());
            xr0Var2.setOrientation(1);
            float f = 0.0f;
            xr0Var2.setAlpha(0.0f);
            this.b.addView(xr0Var2);
            boolean z = xqcVar.resize;
            this.f = !z;
            float f2 = 4.0f;
            this.h = z ? 44 : (int) Math.max(44.0f, (((this.e - pm.M(16.0f)) - (pm.M(4.0f) * (this.c.rows.size() - 1))) / this.c.rows.size()) / pm.p);
            int i2 = 0;
            while (i2 < xqcVar.rows.size()) {
                r7c r7cVar = xqcVar.rows.get(i2);
                LinearLayout linearLayout = new LinearLayout(getContext());
                linearLayout.setOrientation(i);
                xr0Var2.addView(linearLayout, f2i.k(8.0f, i2 == 0 ? 8.0f : f2, 8.0f, i2 == xqcVar.rows.size() - 1 ? 8.0f : f, -1, this.h));
                float size = 1.0f / r7cVar.buttons.size();
                int i3 = i;
                while (i3 < r7cVar.buttons.size()) {
                    wr0 wr0Var = new wr0(this, getContext(), r7cVar.buttons.get(i3));
                    boolean z2 = i3 == 0;
                    boolean z3 = i2 == 0;
                    boolean z4 = i3 == r7cVar.buttons.size() - 1;
                    boolean z5 = i2 == xqcVar.rows.size() - 1;
                    wr0Var.d = z2;
                    wr0Var.e = z3;
                    wr0Var.f = z4;
                    wr0Var.h = z5;
                    wr0Var.a();
                    FrameLayout frameLayout = new FrameLayout(getContext());
                    frameLayout.addView(wr0Var, f2i.c(-1.0f, -1));
                    linearLayout.addView(frameLayout, f2i.m(size, 0, -1, 0, i3 != r7cVar.buttons.size() - 1 ? 4 : 0, 0));
                    wr0Var.setOnClickListener(new j1(this, (byte) 20));
                    bai.b(wr0Var, 0.02f, 1.5f);
                    arrayList.add(wr0Var);
                    wr0Var.a();
                    i3++;
                }
                i2++;
                i = 0;
                f = 0.0f;
                f2 = 4.0f;
            }
            sb9Var.c(xr0Var2, true);
        }
    }

    public void setDelegate(vr0 vr0Var) {
        this.d = vr0Var;
    }

    public void setPanelHeight(int i) {
        xqc xqcVar;
        this.e = i;
        if (!this.f || (xqcVar = this.c) == null || xqcVar.rows.isEmpty()) {
            return;
        }
        int max = !this.f ? 44 : (int) Math.max(44.0f, (((this.e - pm.M(16.0f)) - (pm.M(4.0f) * (this.c.rows.size() - 1))) / this.c.rows.size()) / pm.p);
        this.h = max;
        int M = pm.M(max);
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            g86 g86Var = (g86) it.next();
            int childCount = ((xr0) g86Var.a).getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ((xr0) g86Var.a).getChildAt(i2);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                if (layoutParams.height != M) {
                    layoutParams.height = M;
                    childAt.setLayoutParams(layoutParams);
                }
            }
        }
    }

    @Override // rb9
    public final void c() {
    }

    @Override // nq5
    public final void b(float f) {
    }
}
