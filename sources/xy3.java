// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xy3 extends FrameLayout implements evb {
    public final hvb a;
    public final FrameLayout b;
    public final ImageView c;
    public final u2a d;
    public final m7 e;
    public final int f;
    public wy3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public yjc x;

    public xy3(Context context, hvb hvbVar) {
        super(context);
        this.f = -1;
        this.a = hvbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = pl.M(18.0f);
        int i = lvb.Af;
        Drawable b0 = lvb.b0(M, lvb.v0(i, hvbVar));
        fwb M2 = jwb.M(i);
        frameLayout.setBackground(b0);
        jwb.j(frameLayout, b0, M2, null, hvbVar);
        final byte b = 1;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new gj((byte) 3));
        addView(frameLayout, j0f.d(-1, 36.0f, rt7.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, j0f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        u2a u2aVar = new u2a();
        this.d = u2aVar;
        final byte b2 = 0;
        u2aVar.c(0, false, false);
        int i2 = lvb.Bf;
        u2aVar.a(lvb.v0(i2, hvbVar));
        imageView.setImageDrawable(u2aVar);
        frameLayout.addView(imageView, j0f.e(36, 36, 51));
        m7 m7Var = new m7((byte) 2, context, this);
        this.e = m7Var;
        m7Var.setTextSize(1, 16.0f);
        jwb.D(m7Var, i2, hvbVar);
        jwb.X(m7Var, lvb.G6, hvbVar);
        m7Var.setBackgroundDrawable(null);
        m7Var.setPadding(0, 0, 0, 0);
        m7Var.setMaxLines(1);
        m7Var.setLines(1);
        m7Var.setSingleLine(true);
        m7Var.setImeOptions(268435459);
        m7Var.setHint(ag6.M0(2131745508, null));
        int i3 = lvb.Di;
        jwb.l(m7Var, 30, i3, hvbVar);
        jwb.l(m7Var, 36, i3, hvbVar);
        m7Var.setCursorSize(pl.M(20.0f));
        m7Var.setCursorWidth(1.5f);
        m7Var.setTranslationY(pl.M(-2.0f));
        frameLayout2.addView(m7Var, j0f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        m7Var.addTextChangedListener(new c7(this, (byte) 20));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new e7(hvbVar));
        int i4 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.v0(i4, hvbVar), 1, pl.M(15.0f));
        fwb M3 = jwb.M(i4);
        imageView2.setBackground(f0);
        jwb.j(imageView2, f0, null, M3, hvbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: uy3
            public final /* synthetic */ xy3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                xy3 xy3Var = this.b;
                switch (b3) {
                    case 0:
                        xy3Var.b();
                        break;
                    default:
                        byte b4 = xy3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                xy3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            xy3Var.b();
                            wy3 wy3Var = xy3Var.h;
                            if (wy3Var != null) {
                                wy3Var.M1();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, j0f.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: uy3
            public final /* synthetic */ xy3 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                xy3 xy3Var = this.b;
                switch (b3) {
                    case 0:
                        xy3Var.b();
                        break;
                    default:
                        byte b4 = xy3Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                xy3Var.e.requestFocus();
                                break;
                            }
                        } else {
                            xy3Var.b();
                            wy3 wy3Var = xy3Var.h;
                            if (wy3Var != null) {
                                wy3Var.M1();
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
            wy3 wy3Var = this.h;
            FrameLayout frameLayout = this.b;
            if (wy3Var != null) {
                frameLayout.removeView(wy3Var);
            }
            final byte b = 0;
            final byte b2 = 1;
            wy3 wy3Var2 = new wy3(this, getContext(), i == 1 ? 3 : 0, this.a, z);
            this.h = wy3Var2;
            m7 m7Var = this.e;
            wy3Var2.setDontOccupyWidth(pl.M(16.0f) + ((int) m7Var.getPaint().measureText(((Object) m7Var.getHint()) + "")));
            this.h.setOnScrollIntoOccupiedWidth(new fkc(this) { // from class: vy3
                public final /* synthetic */ xy3 b;

                {
                    this.b = this;
                }

                @Override // fkc
                public final void a(Object obj) {
                    byte b3 = b;
                    xy3 xy3Var = this.b;
                    switch (b3) {
                        case 0:
                            m7 m7Var2 = xy3Var.e;
                            m7Var2.animate().cancel();
                            m7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            xy3Var.d(false);
                            break;
                        default:
                            x9b x9bVar = (x9b) obj;
                            wy3 wy3Var3 = xy3Var.h;
                            if (wy3Var3 != null) {
                                x9b selectedCategory = wy3Var3.getSelectedCategory();
                                wy3 wy3Var4 = xy3Var.h;
                                if (selectedCategory != x9bVar) {
                                    wy3Var4.O1(x9bVar);
                                    String str = x9bVar.a;
                                    int categoryIndex = xy3Var.h.getCategoryIndex();
                                    yjc yjcVar = xy3Var.x;
                                    if (yjcVar != null) {
                                        yjcVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    wy3Var4.O1(null);
                                    yjc yjcVar2 = xy3Var.x;
                                    if (yjcVar2 != null) {
                                        yjcVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            this.h.setOnCategoryClick(new fkc(this) { // from class: vy3
                public final /* synthetic */ xy3 b;

                {
                    this.b = this;
                }

                @Override // fkc
                public final void a(Object obj) {
                    byte b3 = b2;
                    xy3 xy3Var = this.b;
                    switch (b3) {
                        case 0:
                            m7 m7Var2 = xy3Var.e;
                            m7Var2.animate().cancel();
                            m7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            xy3Var.d(false);
                            break;
                        default:
                            x9b x9bVar = (x9b) obj;
                            wy3 wy3Var3 = xy3Var.h;
                            if (wy3Var3 != null) {
                                x9b selectedCategory = wy3Var3.getSelectedCategory();
                                wy3 wy3Var4 = xy3Var.h;
                                if (selectedCategory != x9bVar) {
                                    wy3Var4.O1(x9bVar);
                                    String str = x9bVar.a;
                                    int categoryIndex = xy3Var.h.getCategoryIndex();
                                    yjc yjcVar = xy3Var.x;
                                    if (yjcVar != null) {
                                        yjcVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    wy3Var4.O1(null);
                                    yjc yjcVar2 = xy3Var.x;
                                    if (yjcVar2 != null) {
                                        yjcVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), j0f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void b() {
        this.e.setText("");
        yjc yjcVar = this.x;
        if (yjcVar != null) {
            yjcVar.a(null, -1);
        }
        wy3 wy3Var = this.h;
        if (wy3Var != null) {
            wy3Var.O1(null);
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
        wy3 wy3Var;
        wy3 wy3Var2;
        boolean z2 = this.w;
        m7 m7Var = this.e;
        if (!z2 || ((m7Var.length() == 0 && ((wy3Var2 = this.h) == null || wy3Var2.getSelectedCategory() == null)) || z)) {
            this.d.b((m7Var.length() > 0 || ((wy3Var = this.h) != null && wy3Var.w3 > 0.5f && ((wy3Var != null && wy3Var.r3) || wy3Var.getSelectedCategory() != null))) ? 1 : 0);
            this.w = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), TLObject.FLAG_30));
    }

    @Override // evb
    public final void updateColors() {
        try {
            u2a u2aVar = this.d;
            hvb hvbVar = this.a;
            if (u2aVar != null) {
                u2aVar.a(lvb.v0(lvb.Bf, hvbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            m7 m7Var = this.e;
            if (m7Var != null) {
                int i = lvb.Di;
                m7Var.setCursorColor(lvb.v0(i, hvbVar));
                m7Var.setHandlesColor(lvb.v0(i, hvbVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
