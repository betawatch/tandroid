// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class vy3 extends FrameLayout implements ptb {
    public final stb a;
    public final FrameLayout b;
    public final ImageView c;
    public final o1a d;
    public final l7 e;
    public final int f;
    public uy3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public jic x;

    public vy3(Context context, stb stbVar) {
        super(context);
        this.f = -1;
        this.a = stbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = ol.M(18.0f);
        int i = xtb.Af;
        Drawable b0 = xtb.b0(M, xtb.v0(i, stbVar));
        rub M2 = vub.M(i);
        frameLayout.setBackground(b0);
        vub.j(frameLayout, b0, M2, null, stbVar);
        final byte b = 1;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new fj((byte) 3));
        addView(frameLayout, tye.d(-1, 36.0f, es7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, tye.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        o1a o1aVar = new o1a();
        this.d = o1aVar;
        final byte b2 = 0;
        o1aVar.c(0, false, false);
        int i2 = xtb.Bf;
        o1aVar.a(xtb.v0(i2, stbVar));
        imageView.setImageDrawable(o1aVar);
        frameLayout.addView(imageView, tye.e(36, 36, 51));
        l7 l7Var = new l7((byte) 2, context, this);
        this.e = l7Var;
        l7Var.setTextSize(1, 16.0f);
        vub.D(l7Var, i2, stbVar);
        vub.X(l7Var, xtb.G6, stbVar);
        l7Var.setBackgroundDrawable(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setMaxLines(1);
        l7Var.setLines(1);
        l7Var.setSingleLine(true);
        l7Var.setImeOptions(268435459);
        l7Var.setHint(pf6.M0(2131745551, null));
        int i3 = xtb.Di;
        vub.l(l7Var, 30, i3, stbVar);
        vub.l(l7Var, 36, i3, stbVar);
        l7Var.setCursorSize(ol.M(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setTranslationY(ol.M(-2.0f));
        frameLayout2.addView(l7Var, tye.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        l7Var.addTextChangedListener(new b7(this, (byte) 20));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(stbVar));
        int i4 = xtb.i6;
        eg0 f0 = xtb.f0(xtb.v0(i4, stbVar), 1, ol.M(15.0f));
        rub M3 = vub.M(i4);
        imageView2.setBackground(f0);
        vub.j(imageView2, f0, null, M3, stbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: sy3
            public final /* synthetic */ vy3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                vy3 vy3Var = this.b;
                switch (b3) {
                    case 0:
                        vy3Var.b();
                        break;
                    default:
                        byte b4 = vy3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                vy3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            vy3Var.b();
                            uy3 uy3Var = vy3Var.h;
                            if (uy3Var != null) {
                                uy3Var.N1();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, tye.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: sy3
            public final /* synthetic */ vy3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                vy3 vy3Var = this.b;
                switch (b3) {
                    case 0:
                        vy3Var.b();
                        break;
                    default:
                        byte b4 = vy3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                vy3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            vy3Var.b();
                            uy3 uy3Var = vy3Var.h;
                            if (uy3Var != null) {
                                uy3Var.N1();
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
            uy3 uy3Var = this.h;
            FrameLayout frameLayout = this.b;
            if (uy3Var != null) {
                frameLayout.removeView(uy3Var);
            }
            final byte b = 0;
            final byte b2 = 1;
            uy3 uy3Var2 = new uy3(this, getContext(), i == 1 ? 3 : 0, this.a, z);
            this.h = uy3Var2;
            l7 l7Var = this.e;
            uy3Var2.setDontOccupyWidth(ol.M(16.0f) + ((int) l7Var.getPaint().measureText(((Object) l7Var.getHint()) + "")));
            this.h.setOnScrollIntoOccupiedWidth(new qic(this) { // from class: ty3
                public final /* synthetic */ vy3 b;

                {
                    this.b = this;
                }

                @Override // qic
                public final void a(Object obj) {
                    byte b3 = b;
                    vy3 vy3Var = this.b;
                    switch (b3) {
                        case 0:
                            l7 l7Var2 = vy3Var.e;
                            l7Var2.animate().cancel();
                            l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            vy3Var.d(false);
                            break;
                        default:
                            k8b k8bVar = (k8b) obj;
                            uy3 uy3Var3 = vy3Var.h;
                            if (uy3Var3 != null) {
                                k8b selectedCategory = uy3Var3.getSelectedCategory();
                                uy3 uy3Var4 = vy3Var.h;
                                if (selectedCategory != k8bVar) {
                                    uy3Var4.P1(k8bVar);
                                    String str = k8bVar.a;
                                    int categoryIndex = vy3Var.h.getCategoryIndex();
                                    jic jicVar = vy3Var.x;
                                    if (jicVar != null) {
                                        jicVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    uy3Var4.P1(null);
                                    jic jicVar2 = vy3Var.x;
                                    if (jicVar2 != null) {
                                        jicVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            this.h.setOnCategoryClick(new qic(this) { // from class: ty3
                public final /* synthetic */ vy3 b;

                {
                    this.b = this;
                }

                @Override // qic
                public final void a(Object obj) {
                    byte b3 = b2;
                    vy3 vy3Var = this.b;
                    switch (b3) {
                        case 0:
                            l7 l7Var2 = vy3Var.e;
                            l7Var2.animate().cancel();
                            l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            vy3Var.d(false);
                            break;
                        default:
                            k8b k8bVar = (k8b) obj;
                            uy3 uy3Var3 = vy3Var.h;
                            if (uy3Var3 != null) {
                                k8b selectedCategory = uy3Var3.getSelectedCategory();
                                uy3 uy3Var4 = vy3Var.h;
                                if (selectedCategory != k8bVar) {
                                    uy3Var4.P1(k8bVar);
                                    String str = k8bVar.a;
                                    int categoryIndex = vy3Var.h.getCategoryIndex();
                                    jic jicVar = vy3Var.x;
                                    if (jicVar != null) {
                                        jicVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    uy3Var4.P1(null);
                                    jic jicVar2 = vy3Var.x;
                                    if (jicVar2 != null) {
                                        jicVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), tye.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void b() {
        this.e.setText("");
        jic jicVar = this.x;
        if (jicVar != null) {
            jicVar.a(null, -1);
        }
        uy3 uy3Var = this.h;
        if (uy3Var != null) {
            uy3Var.P1(null);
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
        uy3 uy3Var;
        uy3 uy3Var2;
        boolean z2 = this.w;
        l7 l7Var = this.e;
        if (!z2 || ((l7Var.length() == 0 && ((uy3Var2 = this.h) == null || uy3Var2.getSelectedCategory() == null)) || z)) {
            this.d.b((l7Var.length() > 0 || ((uy3Var = this.h) != null && uy3Var.w3 > 0.5f && ((uy3Var != null && uy3Var.r3) || uy3Var.getSelectedCategory() != null))) ? 1 : 0);
            this.w = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        try {
            o1a o1aVar = this.d;
            stb stbVar = this.a;
            if (o1aVar != null) {
                o1aVar.a(xtb.v0(xtb.Bf, stbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            l7 l7Var = this.e;
            if (l7Var != null) {
                int i = xtb.Di;
                l7Var.setCursorColor(xtb.v0(i, stbVar));
                l7Var.setHandlesColor(xtb.v0(i, stbVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
