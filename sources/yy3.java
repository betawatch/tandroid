// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yy3 extends FrameLayout implements tue {
    public final wue a;
    public final FrameLayout b;
    public final ImageView c;
    public final e0a d;
    public final n7 e;
    public final int f;
    public xy3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public rjf x;

    public yy3(Context context, wue wueVar) {
        super(context);
        this.f = -1;
        this.a = wueVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = pm.M(18.0f);
        int i = ave.uf;
        Drawable Z = ave.Z(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        frameLayout.setBackground(Z);
        bwe.j(frameLayout, Z, M2, null, wueVar);
        final byte b = 1;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new jk((byte) 3));
        addView(frameLayout, g2i.d(-1, 36.0f, ws7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, g2i.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        e0a e0aVar = new e0a();
        this.d = e0aVar;
        final byte b2 = 0;
        e0aVar.c(0, false, false);
        int i2 = ave.vf;
        e0aVar.a(ave.u0(i2, wueVar));
        imageView.setImageDrawable(e0aVar);
        frameLayout.addView(imageView, g2i.e(36, 36, 51));
        n7 n7Var = new n7((byte) 2, context, this);
        this.e = n7Var;
        n7Var.setTextSize(1, 16.0f);
        bwe.D(n7Var, i2, wueVar);
        bwe.X(n7Var, ave.A6, wueVar);
        n7Var.setBackgroundDrawable(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setMaxLines(1);
        n7Var.setLines(1);
        n7Var.setSingleLine(true);
        n7Var.setImeOptions(268435459);
        n7Var.setHint(rf6.M0(2131745365, null));
        int i3 = ave.vi;
        bwe.l(n7Var, 30, i3, wueVar);
        bwe.l(n7Var, 36, i3, wueVar);
        n7Var.setCursorSize(pm.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setTranslationY(pm.M(-2.0f));
        frameLayout2.addView(n7Var, g2i.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        n7Var.addTextChangedListener(new u(this, (byte) 25));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(wueVar));
        int i4 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i4, wueVar), 1, pm.M(15.0f));
        xve M3 = bwe.M(i4);
        imageView2.setBackground(d0);
        bwe.j(imageView2, d0, null, M3, wueVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: vy3
            public final /* synthetic */ yy3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                yy3 yy3Var = this.b;
                switch (b3) {
                    case 0:
                        yy3Var.b();
                        break;
                    default:
                        byte b4 = yy3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                yy3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            yy3Var.b();
                            xy3 xy3Var = yy3Var.h;
                            if (xy3Var != null) {
                                xy3Var.P1();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, g2i.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: vy3
            public final /* synthetic */ yy3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                yy3 yy3Var = this.b;
                switch (b3) {
                    case 0:
                        yy3Var.b();
                        break;
                    default:
                        byte b4 = yy3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                yy3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            yy3Var.b();
                            xy3 xy3Var = yy3Var.h;
                            if (xy3Var != null) {
                                xy3Var.P1();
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
            xy3 xy3Var = this.h;
            FrameLayout frameLayout = this.b;
            if (xy3Var != null) {
                frameLayout.removeView(xy3Var);
            }
            final byte b = 0;
            final byte b2 = 1;
            xy3 xy3Var2 = new xy3(this, getContext(), i == 1 ? 3 : 0, this.a, z);
            this.h = xy3Var2;
            n7 n7Var = this.e;
            xy3Var2.setDontOccupyWidth(pm.M(16.0f) + ((int) n7Var.getPaint().measureText(((Object) n7Var.getHint()) + "")));
            this.h.setOnScrollIntoOccupiedWidth(new yjf(this) { // from class: wy3
                public final /* synthetic */ yy3 b;

                {
                    this.b = this;
                }

                @Override // yjf
                public final void a(Object obj) {
                    byte b3 = b;
                    yy3 yy3Var = this.b;
                    switch (b3) {
                        case 0:
                            n7 n7Var2 = yy3Var.e;
                            n7Var2.animate().cancel();
                            n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            yy3Var.d(false);
                            break;
                        default:
                            j5b j5bVar = (j5b) obj;
                            xy3 xy3Var3 = yy3Var.h;
                            if (xy3Var3 != null) {
                                j5b selectedCategory = xy3Var3.getSelectedCategory();
                                xy3 xy3Var4 = yy3Var.h;
                                if (selectedCategory != j5bVar) {
                                    xy3Var4.R1(j5bVar);
                                    String str = j5bVar.a;
                                    int categoryIndex = yy3Var.h.getCategoryIndex();
                                    rjf rjfVar = yy3Var.x;
                                    if (rjfVar != null) {
                                        rjfVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    xy3Var4.R1(null);
                                    rjf rjfVar2 = yy3Var.x;
                                    if (rjfVar2 != null) {
                                        rjfVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            this.h.setOnCategoryClick(new yjf(this) { // from class: wy3
                public final /* synthetic */ yy3 b;

                {
                    this.b = this;
                }

                @Override // yjf
                public final void a(Object obj) {
                    byte b3 = b2;
                    yy3 yy3Var = this.b;
                    switch (b3) {
                        case 0:
                            n7 n7Var2 = yy3Var.e;
                            n7Var2.animate().cancel();
                            n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            yy3Var.d(false);
                            break;
                        default:
                            j5b j5bVar = (j5b) obj;
                            xy3 xy3Var3 = yy3Var.h;
                            if (xy3Var3 != null) {
                                j5b selectedCategory = xy3Var3.getSelectedCategory();
                                xy3 xy3Var4 = yy3Var.h;
                                if (selectedCategory != j5bVar) {
                                    xy3Var4.R1(j5bVar);
                                    String str = j5bVar.a;
                                    int categoryIndex = yy3Var.h.getCategoryIndex();
                                    rjf rjfVar = yy3Var.x;
                                    if (rjfVar != null) {
                                        rjfVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    xy3Var4.R1(null);
                                    rjf rjfVar2 = yy3Var.x;
                                    if (rjfVar2 != null) {
                                        rjfVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), g2i.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void b() {
        this.e.setText("");
        rjf rjfVar = this.x;
        if (rjfVar != null) {
            rjfVar.a(null, -1);
        }
        xy3 xy3Var = this.h;
        if (xy3Var != null) {
            xy3Var.R1(null);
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
        xy3 xy3Var;
        xy3 xy3Var2;
        boolean z2 = this.w;
        n7 n7Var = this.e;
        if (!z2 || ((n7Var.length() == 0 && ((xy3Var2 = this.h) == null || xy3Var2.getSelectedCategory() == null)) || z)) {
            this.d.b((n7Var.length() > 0 || ((xy3Var = this.h) != null && xy3Var.z3 > 0.5f && ((xy3Var != null && xy3Var.u3) || xy3Var.getSelectedCategory() != null))) ? 1 : 0);
            this.w = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // tue
    public final void updateColors() {
        try {
            e0a e0aVar = this.d;
            wue wueVar = this.a;
            if (e0aVar != null) {
                e0aVar.a(ave.u0(ave.vf, wueVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            n7 n7Var = this.e;
            if (n7Var != null) {
                int i = ave.vi;
                n7Var.setCursorColor(ave.u0(i, wueVar));
                n7Var.setHandlesColor(ave.u0(i, wueVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
