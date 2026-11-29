// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yx3 extends FrameLayout implements tqb {
    public final wqb a;
    public final FrameLayout b;
    public final ImageView c;
    public final vy9 d;
    public final l7 e;
    public final int f;
    public xx3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public kfc x;

    public yx3(Context context, wqb wqbVar) {
        super(context);
        this.f = -1;
        this.a = wqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int L = hm.L(18.0f);
        int i = brb.Af;
        Drawable b0 = brb.b0(L, brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        frameLayout.setBackground(b0);
        asb.j(frameLayout, b0, M, null, wqbVar);
        final byte b = 1;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new yj((byte) 3));
        addView(frameLayout, dve.d(-1, 36.0f, op7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, dve.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        vy9 vy9Var = new vy9();
        this.d = vy9Var;
        final byte b2 = 0;
        vy9Var.c(0, false, false);
        int i2 = brb.Bf;
        vy9Var.a(brb.v0(i2, wqbVar));
        imageView.setImageDrawable(vy9Var);
        frameLayout.addView(imageView, dve.e(36, 36, 51));
        l7 l7Var = new l7((byte) 2, context, this);
        this.e = l7Var;
        l7Var.setTextSize(1, 16.0f);
        asb.D(l7Var, i2, wqbVar);
        asb.X(l7Var, brb.G6, wqbVar);
        l7Var.setBackgroundDrawable(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setMaxLines(1);
        l7Var.setLines(1);
        l7Var.setSingleLine(true);
        l7Var.setImeOptions(268435459);
        l7Var.setHint(nd6.M0(2131745532, null));
        int i3 = brb.Di;
        asb.l(l7Var, 30, i3, wqbVar);
        asb.l(l7Var, 36, i3, wqbVar);
        l7Var.setCursorSize(hm.L(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setTranslationY(hm.L(-2.0f));
        frameLayout2.addView(l7Var, dve.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        l7Var.addTextChangedListener(new b7(this, (byte) 21));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(wqbVar));
        int i4 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i4, wqbVar), 1, hm.L(15.0f));
        wrb M2 = asb.M(i4);
        imageView2.setBackground(f0);
        asb.j(imageView2, f0, null, M2, wqbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: vx3
            public final /* synthetic */ yx3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                yx3 yx3Var = this.b;
                switch (b3) {
                    case 0:
                        yx3Var.b();
                        break;
                    default:
                        byte b4 = yx3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                yx3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            yx3Var.b();
                            xx3 xx3Var = yx3Var.h;
                            if (xx3Var != null) {
                                xx3Var.I1();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, dve.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: vx3
            public final /* synthetic */ yx3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                yx3 yx3Var = this.b;
                switch (b3) {
                    case 0:
                        yx3Var.b();
                        break;
                    default:
                        byte b4 = yx3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                yx3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            yx3Var.b();
                            xx3 xx3Var = yx3Var.h;
                            if (xx3Var != null) {
                                xx3Var.I1();
                                break;
                            }
                        }
                        break;
                }
            }
        });
    }

    public final void a(int i, boolean z) {
        if (this.f != i || this.h == null) {
            xx3 xx3Var = this.h;
            FrameLayout frameLayout = this.b;
            if (xx3Var != null) {
                frameLayout.removeView(xx3Var);
            }
            final byte b = 0;
            final byte b2 = 1;
            xx3 xx3Var2 = new xx3(this, getContext(), i == 1 ? 3 : 0, this.a, z);
            this.h = xx3Var2;
            l7 l7Var = this.e;
            xx3Var2.setDontOccupyWidth(hm.L(16.0f) + ((int) l7Var.getPaint().measureText(((Object) l7Var.getHint()) + "")));
            this.h.setOnScrollIntoOccupiedWidth(new rfc(this) { // from class: wx3
                public final /* synthetic */ yx3 b;

                {
                    this.b = this;
                }

                @Override // rfc
                public final void a(Object obj) {
                    byte b3 = b;
                    yx3 yx3Var = this.b;
                    switch (b3) {
                        case 0:
                            l7 l7Var2 = yx3Var.e;
                            l7Var2.animate().cancel();
                            l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            yx3Var.d(false);
                            break;
                        default:
                            m5b m5bVar = (m5b) obj;
                            xx3 xx3Var3 = yx3Var.h;
                            if (xx3Var3 != null) {
                                m5b selectedCategory = xx3Var3.getSelectedCategory();
                                xx3 xx3Var4 = yx3Var.h;
                                if (selectedCategory != m5bVar) {
                                    xx3Var4.K1(m5bVar);
                                    String str = m5bVar.a;
                                    int categoryIndex = yx3Var.h.getCategoryIndex();
                                    kfc kfcVar = yx3Var.x;
                                    if (kfcVar != null) {
                                        kfcVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    xx3Var4.K1(null);
                                    kfc kfcVar2 = yx3Var.x;
                                    if (kfcVar2 != null) {
                                        kfcVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            this.h.setOnCategoryClick(new rfc(this) { // from class: wx3
                public final /* synthetic */ yx3 b;

                {
                    this.b = this;
                }

                @Override // rfc
                public final void a(Object obj) {
                    byte b3 = b2;
                    yx3 yx3Var = this.b;
                    switch (b3) {
                        case 0:
                            l7 l7Var2 = yx3Var.e;
                            l7Var2.animate().cancel();
                            l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            yx3Var.d(false);
                            break;
                        default:
                            m5b m5bVar = (m5b) obj;
                            xx3 xx3Var3 = yx3Var.h;
                            if (xx3Var3 != null) {
                                m5b selectedCategory = xx3Var3.getSelectedCategory();
                                xx3 xx3Var4 = yx3Var.h;
                                if (selectedCategory != m5bVar) {
                                    xx3Var4.K1(m5bVar);
                                    String str = m5bVar.a;
                                    int categoryIndex = yx3Var.h.getCategoryIndex();
                                    kfc kfcVar = yx3Var.x;
                                    if (kfcVar != null) {
                                        kfcVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    xx3Var4.K1(null);
                                    kfc kfcVar2 = yx3Var.x;
                                    if (kfcVar2 != null) {
                                        kfcVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), dve.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void b() {
        this.e.setText("");
        kfc kfcVar = this.x;
        if (kfcVar != null) {
            kfcVar.a(null, -1);
        }
        xx3 xx3Var = this.h;
        if (xx3Var != null) {
            xx3Var.K1(null);
        }
    }

    public final void c(boolean z) {
        this.w = z;
        if (z) {
            this.d.b(2);
        } else {
            d(true);
        }
    }

    public final void d(boolean z) {
        xx3 xx3Var;
        xx3 xx3Var2;
        boolean z2 = this.w;
        l7 l7Var = this.e;
        if (!z2 || ((l7Var.length() == 0 && ((xx3Var2 = this.h) == null || xx3Var2.getSelectedCategory() == null)) || z)) {
            this.d.b((l7Var.length() > 0 || ((xx3Var = this.h) != null && xx3Var.w3 > 0.5f && ((xx3Var != null && xx3Var.r3) || xx3Var.getSelectedCategory() != null))) ? 1 : 0);
            this.w = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), TLObject.FLAG_30));
    }

    @Override // tqb
    public final void updateColors() {
        try {
            vy9 vy9Var = this.d;
            wqb wqbVar = this.a;
            if (vy9Var != null) {
                vy9Var.a(brb.v0(brb.Bf, wqbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            l7 l7Var = this.e;
            if (l7Var != null) {
                int i = brb.Di;
                l7Var.setCursorColor(brb.v0(i, wqbVar));
                l7Var.setHandlesColor(brb.v0(i, wqbVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
