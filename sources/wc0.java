// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc0 implements jk5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wc0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jk5
    public final void b(lcb lcbVar, RectF rectF) {
        byte b = this.a;
        lcbVar.b = true;
    }

    @Override // jk5
    public final void e(Canvas canvas, RectF rectF) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                kd0 kd0Var = (kd0) obj;
                Paint paint = kd0Var.b0;
                paint.setColor(kd0Var.getThemedColor(eve.U6));
                canvas.drawRect(rectF, paint);
                if (!kd0Var.W) {
                    bd0 bd0Var = kd0Var.a;
                    k45 k45Var = bd0Var.d;
                    k45 k45Var2 = bd0Var.e;
                    kd0 kd0Var2 = bd0Var.S;
                    if (bd0Var.h != null && !Float.isNaN(bd0Var.L)) {
                        canvas.save();
                        canvas.translate(bd0Var.J, bd0Var.K);
                        canvas.clipRect(0.0f, (-r5) / 2.0f, bd0Var.getMeasuredWidth(), (((kd0Var2.d - kd0Var2.c) / 2.0f) * kd0Var2.I) + bd0Var.getMeasuredHeight());
                        float M = pm.M(50.0f);
                        if (bd0Var.f != 1.0f) {
                            k45Var2.c.setAlpha(jq7.d4);
                            f = M;
                            bd0Var.a(canvas, bd0Var.H, bd0Var.I, f, bd0Var.y, k45Var2.c);
                        } else {
                            f = M;
                        }
                        k45Var.c.setAlpha((int) (bd0Var.f * 255.0f));
                        bd0Var.a(canvas, bd0Var.H, bd0Var.I, f, bd0Var.y, k45Var.c);
                        canvas.restore();
                        break;
                    }
                }
                break;
            case 1:
                ws0 ws0Var = (ws0) obj;
                RectF rectF2 = ws0Var.H;
                if (ws0Var.s == null) {
                    xs0 xs0Var = ws0Var.d;
                    mm0.a(xs0Var, canvas, rectF, xs0Var, ws0Var.c);
                    break;
                } else {
                    ws0Var.p0(rectF2);
                    canvas.save();
                    canvas.clipRect(rectF2);
                    xs0 xs0Var2 = ws0Var.d;
                    mm0.b(xs0Var2, canvas, rectF, xs0Var2, ws0Var.c, (int) ((ws0Var.s != null ? Math.min(1.0f, ws0Var.x / 0.22f) : 1.0f) * 255.0f));
                    canvas.restore();
                    break;
                }
            case 2:
                ny0 ny0Var = (ny0) obj;
                ViewGroup viewGroup = ny0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == ny0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 3:
                ((hg1) obj).Q(canvas, rectF);
                break;
            case 4:
                f12 f12Var = (f12) obj;
                Paint paint2 = f12Var.g4;
                if (f12Var.d != null) {
                    tz tzVar = f12Var.i3;
                    float f2 = tzVar.h;
                    float f3 = tzVar.u;
                    float f4 = tzVar.i;
                    float max = Math.max(f3, rectF.bottom);
                    if (max > f3 && f4 > f2) {
                        paint2.setColor(f12Var.i4);
                        paint2.setAlpha((int) (Color.alpha(f12Var.i4) * 1.0f));
                        canvas.drawRect(f2, f3, f4, max, paint2);
                    }
                    int childCount = f12Var.d.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = f12Var.d.getChildAt(i);
                        if (childAt instanceof t02) {
                            t02 t02Var = (t02) childAt;
                            s02 s02Var = t02Var.L;
                            if (t02Var.getVisibility() == 0 && t02Var.getAlpha() > 0.0f) {
                                if (tzVar.m) {
                                    canvas.save();
                                    float f5 = tzVar.h;
                                    float f6 = tzVar.u;
                                    canvas.clipRect(f5, f6, tzVar.i, Math.max(f6, rectF.bottom));
                                    mm0.c(canvas, rectF, t02Var, s02Var);
                                    canvas.restore();
                                } else {
                                    mm0.c(canvas, rectF, t02Var, s02Var);
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case 5:
                d24 d24Var = (d24) obj;
                w04 w04Var = d24Var.T;
                mm0.a(w04Var, canvas, rectF, w04Var, d24Var);
                a04 a04Var = d24Var.l0;
                mm0.a(a04Var, canvas, rectF, a04Var, d24Var);
                a04 a04Var2 = d24Var.H0;
                mm0.a(a04Var2, canvas, rectF, a04Var2, d24Var);
                break;
            case 6:
                ((qe6) obj).k0(canvas, rectF);
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                a89 a89Var = premiumPreviewFragment.a;
                mm0.a(a89Var, canvas, rectF, a89Var, premiumPreviewFragment.h0);
                break;
            case 8:
                RectF rectF3 = ProfileActivity.o7;
                canvas.save();
                canvas.translate(-r0.getScrollX(), -r0.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                break;
            case 9:
                RectF rectF4 = ProfileActivity.o7;
                du8 du8Var = ((ProfileActivity) obj).g1;
                int i2 = du8.V;
                du8Var.S = true;
                du8Var.draw(canvas);
                du8Var.S = false;
                break;
            case 10:
                cs8 cs8Var = (cs8) obj;
                ml0 ml0Var = cs8Var.V2;
                if (ml0Var != null) {
                    ml0Var.e(canvas, rectF);
                    break;
                } else {
                    m79 m79Var = cs8Var.K2;
                    if (m79Var != null) {
                        m79Var.e(canvas, rectF);
                        break;
                    }
                }
                break;
            case 11:
                h1a h1aVar = (h1a) obj;
                a89 a89Var2 = h1aVar.m1;
                mm0.b(a89Var2, canvas, rectF, a89Var2, h1aVar.b, jq7.d4);
                break;
            case 12:
                lda ldaVar = (lda) obj;
                pca pcaVar = ldaVar.z1;
                mm0.a(pcaVar, canvas, rectF, pcaVar, ldaVar.b);
                break;
            case 13:
                szf szfVar = (szf) obj;
                za zaVar = szfVar.a;
                mm0.a(zaVar, canvas, rectF, zaVar, (ViewGroup) szfVar.fragmentView);
                fzf fzfVar = szfVar.e;
                if (fzfVar != null && szfVar.n != null && fzfVar.getVisibility() == 0 && szfVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(szfVar.n.getX() + szfVar.e.getLeft(), szfVar.n.getY() + szfVar.e.getTop());
                    canvas.concat(szfVar.e.getMatrix());
                    if (szfVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, szfVar.e.getWidth(), szfVar.e.getHeight(), (int) (szfVar.e.getAlpha() * 255.0f));
                    }
                    szfVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
            case 14:
                ((b3g) obj).w.draw(canvas);
                break;
            default:
                ((q3g) obj).r.draw(canvas);
                break;
        }
    }
}
