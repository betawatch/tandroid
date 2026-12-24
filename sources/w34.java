// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w34 extends FrameLayout implements e8c {
    public final h8c a;
    public final FrameLayout b;
    public final ImageView c;
    public final jea d;
    public final n7 e;
    public final int f;
    public v34 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public dyc x;

    public w34(Context context, h8c h8cVar) {
        super(context);
        this.f = -1;
        this.a = h8cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = cn.M(18.0f);
        int i = l8c.uf;
        Drawable Z = l8c.Z(M, l8c.u0(i, h8cVar));
        j9c M2 = n9c.M(i);
        frameLayout.setBackground(Z);
        n9c.j(frameLayout, Z, M2, null, h8cVar);
        final byte b = 1;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new tk((byte) 3));
        addView(frameLayout, mgf.d(-1, 36.0f, j38.D1, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, mgf.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        jea jeaVar = new jea();
        this.d = jeaVar;
        final byte b2 = 0;
        jeaVar.c(0, false, false);
        int i2 = l8c.vf;
        jeaVar.a(l8c.u0(i2, h8cVar));
        imageView.setImageDrawable(jeaVar);
        frameLayout.addView(imageView, mgf.e(36, 36, 51));
        n7 n7Var = new n7((byte) 2, context, this);
        this.e = n7Var;
        n7Var.setTextSize(1, 16.0f);
        n9c.D(n7Var, i2, h8cVar);
        n9c.X(n7Var, l8c.A6, h8cVar);
        n7Var.setBackgroundDrawable(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setMaxLines(1);
        n7Var.setLines(1);
        n7Var.setSingleLine(true);
        n7Var.setImeOptions(268435459);
        n7Var.setHint(xo6.M0(2131745395, null));
        int i3 = l8c.vi;
        n9c.l(n7Var, 30, i3, h8cVar);
        n9c.l(n7Var, 36, i3, h8cVar);
        n7Var.setCursorSize(cn.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setTranslationY(cn.M(-2.0f));
        frameLayout2.addView(n7Var, mgf.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        n7Var.addTextChangedListener(new d7(this, (byte) 20));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(h8cVar));
        int i4 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i4, h8cVar), 1, cn.M(15.0f));
        j9c M3 = n9c.M(i4);
        imageView2.setBackground(d0);
        n9c.j(imageView2, d0, null, M3, h8cVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: t34
            public final /* synthetic */ w34 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                w34 w34Var = this.b;
                switch (b3) {
                    case 0:
                        w34Var.b();
                        break;
                    default:
                        byte b4 = w34Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                w34Var.e.requestFocus();
                                break;
                            }
                        } else {
                            w34Var.b();
                            v34 v34Var = w34Var.h;
                            if (v34Var != null) {
                                v34Var.O1();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(imageView2, mgf.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: t34
            public final /* synthetic */ w34 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                w34 w34Var = this.b;
                switch (b3) {
                    case 0:
                        w34Var.b();
                        break;
                    default:
                        byte b4 = w34Var.d.k;
                        if (b4 != 1) {
                            if (b4 == 0) {
                                w34Var.e.requestFocus();
                                break;
                            }
                        } else {
                            w34Var.b();
                            v34 v34Var = w34Var.h;
                            if (v34Var != null) {
                                v34Var.O1();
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
            v34 v34Var = this.h;
            FrameLayout frameLayout = this.b;
            if (v34Var != null) {
                frameLayout.removeView(v34Var);
            }
            final byte b = 0;
            final byte b2 = 1;
            v34 v34Var2 = new v34(this, getContext(), i == 1 ? 3 : 0, this.a, z);
            this.h = v34Var2;
            n7 n7Var = this.e;
            v34Var2.setDontOccupyWidth(cn.M(16.0f) + ((int) n7Var.getPaint().measureText(((Object) n7Var.getHint()) + "")));
            this.h.setOnScrollIntoOccupiedWidth(new kyc(this) { // from class: u34
                public final /* synthetic */ w34 b;

                {
                    this.b = this;
                }

                @Override // kyc
                public final void a(Object obj) {
                    byte b3 = b;
                    w34 w34Var = this.b;
                    switch (b3) {
                        case 0:
                            n7 n7Var2 = w34Var.e;
                            n7Var2.animate().cancel();
                            n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            w34Var.d(false);
                            break;
                        default:
                            fmb fmbVar = (fmb) obj;
                            v34 v34Var3 = w34Var.h;
                            if (v34Var3 != null) {
                                fmb selectedCategory = v34Var3.getSelectedCategory();
                                v34 v34Var4 = w34Var.h;
                                if (selectedCategory != fmbVar) {
                                    v34Var4.Q1(fmbVar);
                                    String str = fmbVar.a;
                                    int categoryIndex = w34Var.h.getCategoryIndex();
                                    dyc dycVar = w34Var.x;
                                    if (dycVar != null) {
                                        dycVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    v34Var4.Q1(null);
                                    dyc dycVar2 = w34Var.x;
                                    if (dycVar2 != null) {
                                        dycVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            this.h.setOnCategoryClick(new kyc(this) { // from class: u34
                public final /* synthetic */ w34 b;

                {
                    this.b = this;
                }

                @Override // kyc
                public final void a(Object obj) {
                    byte b3 = b2;
                    w34 w34Var = this.b;
                    switch (b3) {
                        case 0:
                            n7 n7Var2 = w34Var.e;
                            n7Var2.animate().cancel();
                            n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                            w34Var.d(false);
                            break;
                        default:
                            fmb fmbVar = (fmb) obj;
                            v34 v34Var3 = w34Var.h;
                            if (v34Var3 != null) {
                                fmb selectedCategory = v34Var3.getSelectedCategory();
                                v34 v34Var4 = w34Var.h;
                                if (selectedCategory != fmbVar) {
                                    v34Var4.Q1(fmbVar);
                                    String str = fmbVar.a;
                                    int categoryIndex = w34Var.h.getCategoryIndex();
                                    dyc dycVar = w34Var.x;
                                    if (dycVar != null) {
                                        dycVar.a(str, Integer.valueOf(categoryIndex));
                                        break;
                                    }
                                } else {
                                    v34Var4.Q1(null);
                                    dyc dycVar2 = w34Var.x;
                                    if (dycVar2 != null) {
                                        dycVar2.a(null, -1);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), mgf.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    public final void b() {
        this.e.setText("");
        dyc dycVar = this.x;
        if (dycVar != null) {
            dycVar.a(null, -1);
        }
        v34 v34Var = this.h;
        if (v34Var != null) {
            v34Var.Q1(null);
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
        v34 v34Var;
        v34 v34Var2;
        boolean z2 = this.w;
        n7 n7Var = this.e;
        if (!z2 || ((n7Var.length() == 0 && ((v34Var2 = this.h) == null || v34Var2.getSelectedCategory() == null)) || z)) {
            this.d.b((n7Var.length() > 0 || ((v34Var = this.h) != null && v34Var.z3 > 0.5f && ((v34Var != null && v34Var.u3) || v34Var.getSelectedCategory() != null))) ? 1 : 0);
            this.w = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
    }

    @Override // e8c
    public final void updateColors() {
        try {
            jea jeaVar = this.d;
            h8c h8cVar = this.a;
            if (jeaVar != null) {
                jeaVar.a(l8c.u0(l8c.vf, h8cVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            n7 n7Var = this.e;
            if (n7Var != null) {
                int i = l8c.vi;
                n7Var.setCursorColor(l8c.u0(i, h8cVar));
                n7Var.setHandlesColor(l8c.u0(i, h8cVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
