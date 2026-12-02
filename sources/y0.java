// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y0 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x050f  */
    @Override // vhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        i3d i3dVar;
        String str;
        String str2;
        File file;
        String str3;
        FrameLayout frameLayout;
        String str4;
        Uri uri;
        int i;
        float f;
        jp jpVar;
        yv0 yv0Var;
        ov1 ov1Var;
        as1 as1Var;
        int i2;
        byte b = this.a;
        byte b2 = 16;
        byte b3 = 8;
        byte b4 = 2;
        int i3 = 0;
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                z0 z0Var = (z0) obj3;
                String str5 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                    String replace = str5.replace("️", "");
                    int i4 = 0;
                    while (true) {
                        if (i4 < tL_messages_stickerSet.packs.size()) {
                            if (tL_messages_stickerSet.packs.get(i4).documents.isEmpty() || !TextUtils.equals(tL_messages_stickerSet.packs.get(i4).emoticon.replace("️", ""), replace)) {
                                i4++;
                            } else {
                                long longValue = tL_messages_stickerSet.packs.get(i4).documents.get(0).longValue();
                                for (int i5 = 0; i5 < tL_messages_stickerSet.documents.size(); i5++) {
                                    if (tL_messages_stickerSet.documents.get(i5).id == longValue) {
                                        document = tL_messages_stickerSet.documents.get(i5);
                                    }
                                }
                            }
                        }
                    }
                    document = null;
                    if (document != null) {
                        z0Var.h.k(iq5.b(document), "24_24", iq5.c(ud4.x(document.thumbs, 24, false, null, false), document), "24_24", yw3.g(str5), null);
                        break;
                    }
                }
                break;
            case 1:
                o oVar = (o) obj3;
                Activity activity = (Activity) obj2;
                Integer num = (Integer) obj;
                rw rwVar = oVar.L;
                yc[] ycVarArr = oVar.U0;
                if ((!oVar.v0[0].b() || oVar.v0[0].c.F != null) && oVar.M != null) {
                    if (num.intValue() == 1) {
                        vt vtVar = oVar.i0;
                        int M = gl.M(56.0f);
                        oVar.K0 = M;
                        vtVar.setHeight(M);
                        oVar.i0.h(true);
                        break;
                    } else if (num.intValue() == 2) {
                        boolean e = oVar.v0[0].e();
                        m[] mVarArr = oVar.v0;
                        if (!e) {
                            TLRPC.WebPage webPage = mVarArr[0].c.F;
                            if (webPage != null) {
                                str4 = webPage.url;
                            }
                        } else if (mVarArr[0].getWebView() != null) {
                            str4 = oVar.v0[0].getWebView().getUrl();
                        }
                        String r = cw0.r(str4);
                        oVar.Y(new jja(oVar.M, null, r, false, r, false, gl.B(oVar.i0.getBackgroundColor()) < 0.721f ? new d73() : null));
                        break;
                    } else if (num.intValue() == 6) {
                        boolean e2 = oVar.v0[0].e();
                        m[] mVarArr2 = oVar.v0;
                        if (!e2) {
                            m mVar = mVarArr2[0];
                            TLRPC.WebPage webPage2 = mVar.c.F;
                            if (webPage2 != null) {
                                str3 = webPage2.url;
                                frameLayout = mVar;
                            }
                        } else if (mVarArr2[0].getWebView() != null) {
                            str3 = oVar.v0[0].getWebView().getUrl();
                            frameLayout = oVar.v0[0].f;
                        }
                        o.c(str3, oVar.Y, frameLayout, rwVar, null);
                        break;
                    } else if (num.intValue() == 7) {
                        lg0 lg0Var = new lg0();
                        lg0Var.a = true;
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.showAsSheet(new om0(rwVar != null ? new ws(oVar, b4) : null, new ts(oVar, b4)), lg0Var);
                            break;
                        }
                    } else {
                        byte b5 = 3;
                        if (num.intValue() == 8) {
                            lg0 lg0Var2 = new lg0();
                            lg0Var2.a = true;
                            e S2 = LaunchActivity.S();
                            if (S2 != null) {
                                S2.showAsSheet(new nj5(rwVar != null ? new ws(oVar, b5) : null, new ts(oVar, b5)), lg0Var2);
                                break;
                            }
                        } else if (num.intValue() == 9) {
                            if (oVar.v0[0].getWebView() != null) {
                                oVar.v0[0].getWebView().goForward();
                                break;
                            }
                        } else if (num.intValue() != 3) {
                            byte b6 = 4;
                            if (num.intValue() == 4) {
                                if (oVar.v0[0].e()) {
                                    e S3 = LaunchActivity.S();
                                    if (S3 != null) {
                                        lg0 lg0Var3 = new lg0();
                                        lg0Var3.a = true;
                                        S3.showAsSheet(new b3d(new ts(oVar, b5)), lg0Var3);
                                        break;
                                    }
                                } else {
                                    yx0 i6 = zo8.i(oVar.M, false, 1, null);
                                    i6.t0 = false;
                                    LinearLayout linearLayout = new LinearLayout(oVar.M);
                                    linearLayout.setPadding(0, 0, 0, gl.M(4.0f));
                                    linearLayout.setOrientation(1);
                                    li5 li5Var = new li5(oVar.M, (atb) null);
                                    li5Var.setText(ue6.M0(2131750561, null));
                                    linearLayout.addView(li5Var, vxe.t(-2, -2, 51, 3, 1, 3, 0));
                                    linearLayout.addView(new ax(oVar, oVar.M), vxe.t(-1, -2, 51, 3, 0, 3, 0));
                                    li5 li5Var2 = new li5(oVar.M, (atb) null);
                                    li5Var2.setText(ue6.M0(2131750556, null));
                                    linearLayout.addView(li5Var2, vxe.t(-2, -2, 51, 3, 4, 3, 2));
                                    int i7 = 0;
                                    while (i7 < b4) {
                                        Activity activity2 = oVar.M;
                                        yc ycVar = new yc((Context) activity2, (byte) (z ? 1 : 0));
                                        byte b7 = b2;
                                        int i8 = etb.i6;
                                        rf0 f0 = etb.f0(etb.w0(null, i8, false), b4, -1);
                                        ytb M2 = cub.M(i8);
                                        ycVar.setBackground(f0);
                                        cub.j(ycVar, f0, null, M2, null);
                                        RadioButton radioButton = new RadioButton(activity2);
                                        ycVar.b = radioButton;
                                        radioButton.setSize(gl.M(20.0f));
                                        cub.O(radioButton, etb.D5, etb.E5, null);
                                        boolean z5 = ue6.a0;
                                        ycVar.addView(radioButton, vxe.d(22, 22.0f, (z5 ? 5 : 3) | 48, z5 ? 0 : 22, 13.0f, z5 ? 22 : 0, 0.0f));
                                        TextView textView = new TextView(activity2);
                                        cub.X(textView, etb.G6, null);
                                        zo8.w(textView, 1, 16.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((ue6.a0 ? 5 : 3) | 16);
                                        boolean z6 = ue6.a0;
                                        ycVar.addView(textView, vxe.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 17 : 62, 0.0f, z6 ? 62 : 17, 0.0f));
                                        ycVarArr[i7] = ycVar;
                                        if (i7 == 0) {
                                            String M0 = ue6.M0(2131751557, null);
                                            Typeface typeface = Typeface.DEFAULT;
                                            textView.setText(M0);
                                            textView.setTypeface(typeface);
                                            ycVar.setContentDescription(M0);
                                            ycVar.invalidate();
                                        } else if (i7 == 1) {
                                            Typeface typeface2 = Typeface.SERIF;
                                            textView.setText("Serif");
                                            textView.setTypeface(typeface2);
                                            ycVar.setContentDescription("Serif");
                                            ycVar.invalidate();
                                        }
                                        ((RadioButton) ycVarArr[i7].b).a(i7 == oVar.a, false);
                                        ycVarArr[i7].setTag(Integer.valueOf(i7));
                                        ycVarArr[i7].setOnClickListener(new us(oVar, b6));
                                        linearLayout.addView(ycVarArr[i7], vxe.o(-1, 50));
                                        i7++;
                                        b2 = b7;
                                        b4 = 2;
                                    }
                                    i6.N = linearLayout;
                                    oVar.J = i6;
                                    oVar.Y(i6);
                                    break;
                                }
                            } else if (num.intValue() != 5) {
                                if (num.intValue() == 10 && (i3dVar = oVar.v0[0].F) != null && i3dVar.b() != null) {
                                    oVar.e(i3dVar.b(), null, 1);
                                    break;
                                }
                            } else if (oVar.v0[0].e() && oVar.v0[0].getWebView() != null) {
                                oVar.v0[0].getWebView().reload();
                                break;
                            }
                        } else {
                            boolean e3 = oVar.v0[0].e();
                            m[] mVarArr3 = oVar.v0;
                            if (!e3) {
                                TLRPC.WebPage webPage3 = mVarArr3[0].c.F;
                                if (webPage3 != null) {
                                    String str6 = webPage3.url;
                                    TL_iv.Page page = webPage3.cached_page;
                                    if (page != null) {
                                        file = page.local;
                                        str = str6;
                                        str2 = null;
                                    } else {
                                        str = str6;
                                        str2 = null;
                                        file = null;
                                    }
                                }
                            } else if (mVarArr3[0].getWebView() != null) {
                                str = oVar.v0[0].getWebView().getUrl();
                                str2 = oVar.v0[0].getWebView().getOpenURL();
                                file = null;
                            }
                            Activity activity3 = oVar.M;
                            if (activity3 != null && !activity3.isFinishing()) {
                                if (file != null) {
                                    String E = ud4.E(file);
                                    Pattern pattern = ho6.a;
                                    gl.t2(file, null, ("diff".equalsIgnoreCase(E) || "patch".equalsIgnoreCase(E)) ? "text/x-diff" : "text/markdown", oVar.M, null, true);
                                    break;
                                } else if (str != null) {
                                    String K0 = gl.K0(str2, true);
                                    String K02 = gl.K0(str, true);
                                    dt dtVar = new dt(oVar, str, z4 ? 1 : 0);
                                    et etVar = new et(oVar, K02, K0, z3 ? 1 : 0);
                                    if (!oVar.v0[0].e() || !fg7.s1(oVar.Y).T2(K02) || fg7.s1(oVar.Y).R2(true)) {
                                        dtVar.run();
                                        break;
                                    } else {
                                        ij.l0(activity, null, str, true, new tf2((Object) etVar, (Object) dtVar, (byte) (z2 ? 1 : 0)));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 2:
                m mVar2 = (m) obj3;
                Activity activity4 = (Activity) obj2;
                String str7 = (String) obj;
                if (!TextUtils.isEmpty(str7) && mVar2.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str7.trim());
                    gl.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i9 = 0;
                    while (i3 < uRLSpanArr.length) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i3]), length);
                        i9 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i3]), i9);
                        i3++;
                    }
                    Pattern pattern2 = Utilities.a;
                    try {
                        uri = Uri.parse(str7);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if (uri == null || !TextUtils.equals(uri.getScheme(), "javascript")) {
                        if ((uRLSpanArr.length <= 0 || length != 0 || i9 <= 0) && (uri == null || uri.getScheme() == null)) {
                            eb.b(activity4, str7);
                            yv0 webView = mVar2.getWebView();
                            String str8 = w0a.a().b;
                            webView.loadUrl(str8 != null ? str8 + URLEncoder.encode(str7) : null);
                            break;
                        } else {
                            if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                                str7 = y01.x(uri, "https", null, uri.getEncodedPath(), "/");
                            }
                            mVar2.getWebView().loadUrl(str7);
                            break;
                        }
                    }
                }
                break;
            case 3:
                gl.d3(new gv6((zh0) obj3, (String) obj, (Runnable) obj2, b2));
                break;
            case 4:
                er0 er0Var = (er0) obj3;
                ku0 ku0Var = (ku0) obj2;
                int[] iArr = (int[]) obj;
                er0Var.getClass();
                boolean z7 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z7 = true;
                    }
                    i3++;
                }
                er0Var.d = true;
                er0Var.e = true;
                er0Var.j();
                Iterator it = er0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                ku0Var.a(Boolean.TRUE, Boolean.valueOf(z7));
                break;
            case 5:
                er0 er0Var2 = (er0) obj3;
                yr8 yr8Var = (yr8) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z8 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z8 = true;
                    }
                    i3++;
                }
                er0Var2.d = z8;
                er0Var2.e = z8;
                er0Var2.j();
                Iterator it2 = er0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (yr8Var != null) {
                    yr8Var.run();
                    break;
                }
                break;
            case 6:
                ((File[]) obj3)[0] = (File) obj;
                ((ps0) obj2).run();
                break;
            case 7:
                ((dx0) obj3).d.E.D((String) obj2, (String) obj, false);
                break;
            case 8:
                ky0 ky0Var = (ky0) obj3;
                jy0 jy0Var = (jy0) obj2;
                e eVar = (e) obj;
                if (eVar != null) {
                    if ((eVar instanceof ov1) && (as1Var = (ov1Var = (ov1) eVar).a0) != null) {
                        as1Var.V();
                        ov1Var.a0.O0(true, false, true);
                    }
                    if (eVar.getContext() != null && eVar.getParentActivity() != null) {
                        ix0 ix0Var = new ix0(eVar.getContext(), eVar.getResourceProvider());
                        ix0Var.m0 = eVar.getParentActivity();
                        if (jy0Var != null && jy0Var.a != null) {
                            ix0Var.G0 = true;
                            boolean z9 = jy0Var.o;
                            ix0Var.X = z9;
                            if (z9) {
                                ix0Var.A(jy0Var.r, false);
                            }
                            if (jy0Var.n) {
                                i = jy0Var.q;
                            } else {
                                int i10 = jy0Var.p;
                                if (i10 < 0) {
                                    i10 = etb.d6;
                                }
                                i = etb.v0(i10, ix0Var.G);
                            }
                            ix0Var.y(i, jy0Var.n, false);
                            ix0Var.D(jy0Var.s, false);
                            ix0Var.H0 = jy0Var.j;
                            ix0Var.I0 = jy0Var.k;
                            boolean z10 = jy0Var.u;
                            ix0Var.y0 = z10;
                            ax0 ax0Var = ix0Var.E;
                            ax0Var.setIsBackButtonVisible(z10);
                            ix0Var.x.setAllowSwipes(jy0Var.l);
                            gl.M3(ix0Var.Y.getBackButton(), ix0Var.y0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            jq0 jq0Var = ix0Var.o0;
                            if (jq0Var != null) {
                                boolean z11 = ix0Var.y0;
                                jq0Var.L = z11;
                                jq0Var.M.d(z11);
                                jq0Var.invalidate();
                            }
                            ix0Var.t0 = jy0Var.y;
                            ix0Var.B0 = Boolean.valueOf(jy0Var.B);
                            ix0Var.C0 = jy0Var.C;
                            is0 is0Var = jy0Var.K;
                            ix0Var.D0 = is0Var;
                            if (is0Var != null) {
                                fs0 fs0Var = is0Var.r;
                                SensorManager sensorManager = is0Var.a;
                                if (is0Var.l) {
                                    is0Var.l = false;
                                    if (sensorManager != null) {
                                        Sensor sensor = is0Var.b;
                                        if (sensor != null) {
                                            f = 0.721f;
                                            sensorManager.registerListener(is0Var.n, sensor, is0.a(is0Var.c));
                                        } else {
                                            f = 0.721f;
                                        }
                                        Sensor sensor2 = is0Var.d;
                                        if (sensor2 != null) {
                                            sensorManager.registerListener(is0Var.p, sensor2, is0.a(is0Var.e));
                                        }
                                        Sensor sensor3 = is0Var.g;
                                        if (sensor3 != null) {
                                            sensorManager.registerListener(fs0Var, sensor3, is0.a(is0Var.h));
                                        }
                                        Sensor sensor4 = is0Var.f;
                                        if (sensor4 != null) {
                                            sensorManager.registerListener(fs0Var, sensor4, is0.a(is0Var.h));
                                        }
                                        Sensor sensor5 = is0Var.i;
                                        if (sensor5 != null) {
                                            sensorManager.registerListener(is0Var.t, sensor5, is0.a(is0Var.j));
                                        }
                                        jpVar = jy0Var.w;
                                        if (jpVar != null) {
                                            ex0 ex0Var = ix0Var.n0;
                                            int totalHeight = ex0Var.getTotalHeight();
                                            ex0Var.e = jpVar;
                                            ip0[] ip0VarArr = ex0Var.f;
                                            kp0.b(ip0VarArr[0].l, (jp0) jpVar.c, false);
                                            kp0.b(ip0VarArr[1].l, (jp0) jpVar.d, false);
                                            ex0Var.invalidate();
                                            if (totalHeight != ex0Var.getTotalHeight() && ex0Var.r != null) {
                                                int totalHeight2 = ex0Var.getTotalHeight();
                                                Runnable runnable = ex0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    gl.e3(runnable, 200L);
                                                } else {
                                                    runnable.run();
                                                }
                                            }
                                            int i11 = jpVar.b;
                                            Paint paint = ex0Var.a;
                                            ex0Var.e.b = i11;
                                            paint.setColor(i11);
                                            ex0Var.d.a(i11, true);
                                        }
                                        ix0Var.C(jy0Var.z, false, jy0Var.A);
                                        z4d z4dVar = jy0Var.a;
                                        ix0Var.I = z4dVar == null ? z4dVar.a : dgc.t0;
                                        yv0Var = jy0Var.b;
                                        if (yv0Var == null) {
                                            yv0Var.onResume();
                                            ax0Var.L(ix0Var.I, jy0Var.b, jy0Var.d, jy0Var.f, jy0Var.e);
                                            boolean z12 = jy0Var.t || jy0Var.b.b;
                                            String str9 = jy0Var.x;
                                            ax0Var.e("setState(" + z12 + ", " + str9 + ")");
                                            ax0Var.O = z12;
                                            ax0Var.b = str9;
                                            if (etb.I.o() != jy0Var.D) {
                                                ax0Var.w();
                                            }
                                        } else {
                                            z4dVar.q = null;
                                            z4dVar.r = 0L;
                                        }
                                        ix0Var.x(eVar, jy0Var.a);
                                        ix0Var.d0 = jy0Var.v;
                                        if (jy0Var.G) {
                                            ix0Var.X0 = true;
                                            ix0Var.j();
                                            bw bwVar = ix0Var.Z0;
                                            String r2 = ix0Var.o() ? ix0Var.x0.e : rgc.r(fg7.s1(ix0Var.I).X1(Long.valueOf(ix0Var.J)));
                                            String str10 = jy0Var.H;
                                            ix0Var.Y0 = str10;
                                            bwVar.a(r2, str10);
                                            bw bwVar2 = ix0Var.Z0;
                                            Paint paint2 = ix0Var.R;
                                            bwVar2.b(gl.B(paint2.getColor()) <= f, false);
                                            ix0Var.Z0.setBackgroundColor(paint2.getColor());
                                            ix0Var.Z0.setVisibility(0);
                                            ix0Var.Z0.setAlpha(1.0f);
                                        }
                                        ix0Var.t(jy0Var.L);
                                        ky0Var.h(ky0Var.x, jy0Var, false);
                                        ix0Var.show();
                                        break;
                                    }
                                }
                            }
                            f = 0.721f;
                            jpVar = jy0Var.w;
                            if (jpVar != null) {
                            }
                            ix0Var.C(jy0Var.z, false, jy0Var.A);
                            z4d z4dVar2 = jy0Var.a;
                            ix0Var.I = z4dVar2 == null ? z4dVar2.a : dgc.t0;
                            yv0Var = jy0Var.b;
                            if (yv0Var == null) {
                            }
                            ix0Var.x(eVar, jy0Var.a);
                            ix0Var.d0 = jy0Var.v;
                            if (jy0Var.G) {
                            }
                            ix0Var.t(jy0Var.L);
                            ky0Var.h(ky0Var.x, jy0Var, false);
                            ix0Var.show();
                        }
                    }
                }
                break;
            case 9:
                py0 py0Var = (py0) obj2;
                ((jy0) obj3).m = (Bitmap) obj;
                py0Var.d().setDrawingFromOverlay(false);
                py0Var.release();
                break;
            case 10:
                ry0 ry0Var = (ry0) obj2;
                sy0 sy0Var = (sy0) ((oy0) obj3).q;
                if (((Boolean) obj).booleanValue()) {
                    ry0Var.a(1.0f);
                    if (sy0Var.a.getTabs().isEmpty()) {
                        sy0Var.a(false);
                        break;
                    }
                } else {
                    ry0Var.a(0.0f);
                    break;
                }
                break;
            case 11:
                View view = (View) obj3;
                w41 w41Var = (w41) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (view != null) {
                    view.requestFocus();
                }
                gl.u1(w41Var);
                gl.e3(runnable2, 80L);
                break;
            case 12:
                tc1 tc1Var = (tc1) obj3;
                yc1 yc1Var = (yc1) obj2;
                Boolean bool = (Boolean) obj;
                tc1Var.a.f(bool.booleanValue());
                tc1Var.f(bool.booleanValue() ? yc1Var : null);
                break;
            case 13:
                kh1 kh1Var = (kh1) obj3;
                vhc vhcVar = (vhc) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                boolean startsWith = tL_error.text.startsWith("FLOOD_WAIT");
                String str11 = tL_error.text;
                if (startsWith) {
                    kh1Var.f = Utilities.z(str11).intValue();
                } else if (str11.startsWith("BOOSTS_EMPTY")) {
                    kh1Var.b = true;
                }
                kh1Var.a = false;
                vhcVar.a(kh1Var);
                break;
            case 14:
                ki1 ki1Var = (ki1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                ki1Var.c = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    int i12 = tL_premium_boostsStatus.level;
                    ki1Var.b = i12;
                    if (chat != null) {
                        chat.flags |= 1024;
                        chat.level = i12;
                    }
                }
                ki1Var.e1(true);
                o51 o51Var = ki1Var.Q;
                if (o51Var != null) {
                    o51Var.setLoading(false);
                    break;
                }
                break;
            case 15:
                bi1 bi1Var = (bi1) obj3;
                wf7 wf7Var = (wf7) obj2;
                View view2 = (View) obj;
                if (view2 instanceof ai1) {
                    ai1 ai1Var = (ai1) view2;
                    ai1Var.setBackgroundColor(etb.v0(etb.d6, bi1Var.a));
                    bi1Var.b.getClass();
                    int S4 = RecyclerView.S(view2);
                    if (wf7Var != null) {
                        ArrayList arrayList = wf7Var.c;
                        if (S4 >= 0 && S4 < arrayList.size()) {
                            ai1Var.a((vf7) arrayList.get(S4));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 16:
                o76 o76Var = (o76) obj2;
                o76Var.m1((kh1) obj);
                ((wj1) obj3).m0.showDialog(o76Var);
                break;
            case 17:
                ov1 ov1Var2 = (ov1) obj3;
                ov1Var2.getClass();
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = ov1Var2.getMessagesController().j1(ov1Var2.l6);
                tL_messages_sendQuickReplyMessages.shortcut_id = ((s59) obj2).a;
                ov1Var2.getConnectionsManager().sendRequest(tL_messages_sendQuickReplyMessages, null);
                as1 as1Var2 = ov1Var2.a0;
                if (as1Var2 != null) {
                    as1Var2.setFieldText(null);
                    break;
                }
                break;
            case 18:
                ov1 ov1Var3 = (ov1) obj3;
                ov1Var3.getClass();
                mca b8 = mca.b((String) obj2, ov1Var3.l6, ov1Var3.F5, ov1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                b8.K = ov1Var3.X6();
                b8.Q = ((Long) obj).longValue();
                b8.R = ov1Var3.j7();
                b8.T = ov1Var3.y5;
                ov1Var3.getSendMessagesHelper().q0(b8);
                ov1Var3.a0.setFieldText("");
                ov1Var3.D7(false);
                break;
            case 19:
                ov1 ov1Var4 = (ov1) obj3;
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                if (ov1Var4.g4 == 1) {
                    ij.I(ov1Var4.getParentActivity(), ov1Var4.l6, new he((Object) ov1Var4, (Object) botInlineResult, (Object) l, (byte) 12), ov1Var4.Da);
                    break;
                } else {
                    ov1Var4.zb(botInlineResult, true, 0, l.longValue());
                    break;
                }
            case 20:
                ((ov1) obj3).P9((wg5[]) obj2, (hx5) obj);
                break;
            case 21:
                ov1 ov1Var5 = (ov1) obj3;
                hd[] hdVarArr = (hd[]) obj2;
                TL_stats.TL_statsPollStats tL_statsPollStats = (TL_stats.TL_statsPollStats) obj;
                try {
                    hdVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                hdVarArr[0] = null;
                if (tL_statsPollStats != null) {
                    if (tL_statsPollStats.votes_graph instanceof TL_stats.TL_statsGraphError) {
                        et2.u(null, 2131746871, p31.b0(ov1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new dn8(ov1Var5.getParentActivity(), ov1Var5.Da, tL_statsPollStats).show();
                        break;
                    }
                }
                break;
            case 22:
                ov1 ov1Var6 = (ov1) obj3;
                z77 z77Var = (z77) obj2;
                TLRPC.SuggestedPost c = ((la7) obj).c();
                if (z77Var != null && z77Var.k != null) {
                    ov1Var6.getMessagesController().e(z77Var, c);
                    break;
                }
                break;
            case 23:
                ((ov1) obj3).Yb = true;
                ((xj1) obj2).run();
                break;
            case 24:
                s59 s59Var = (s59) obj2;
                String str12 = (String) obj;
                ov1 ov1Var7 = ((cr1) obj3).b;
                if (s59Var != null) {
                    i2 = ((e) ov1Var7).currentAccount;
                    t59.f(i2).k(s59Var.a, str12);
                }
                ov1Var7.f4 = str12;
                ov1Var7.p1.setTitle(str12);
                break;
            case 25:
                z77 z77Var2 = (z77) obj2;
                Long l2 = (Long) obj;
                ov1 ov1Var8 = ((yu1) obj3).a;
                if (ov1Var8.r5()) {
                    mca b9 = mca.b(z77Var2.C0(), ov1Var8.l6, ov1Var8.F5, ov1Var8.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b9.K = ov1Var8.X6();
                    b9.W = l2.longValue();
                    ov1Var8.getSendMessagesHelper().q0(b9);
                    break;
                }
                break;
            case 26:
                yc2 yc2Var = (yc2) obj2;
                ov1 ov1Var9 = ((yu1) obj3).a;
                if (((Boolean) obj).booleanValue()) {
                    while (i3 < ov1Var9.A0.getChildCount()) {
                        View childAt = ov1Var9.A0.getChildAt(i3);
                        if (childAt instanceof yc2) {
                            yc2 yc2Var2 = (yc2) childAt;
                            if (yc2Var2.getMessageObject() != null && yc2Var2.getMessageObject().o4()) {
                                yc2Var2.K3();
                            }
                        }
                        i3++;
                    }
                    break;
                } else {
                    if (yc2Var.getMessageObject() != null) {
                        yc2Var.getMessageObject().t2 = Boolean.FALSE;
                    }
                    yc2Var.K3();
                    break;
                }
                break;
            case 27:
                yu1 yu1Var = (yu1) obj3;
                y0 y0Var = (y0) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ov1 ov1Var10 = yu1Var.a;
                if (booleanValue) {
                    ov1Var10.getMessagesController().S4(true);
                    p31.b0(ov1Var10).P(R.raw.chats_infotip, gl.E2(gl.O2(ue6.M0(2131745289, null), -1, 2, new hu1(yu1Var, b3), null), true)).k(true);
                    y0Var.a(Boolean.TRUE);
                    break;
                } else {
                    p31.b0(ov1Var10).I(R.raw.error, ue6.M0(2131754296, null), ue6.M0(2131754297, null)).j();
                    break;
                }
            case 28:
                TLRPC.Message message = (TLRPC.Message) obj2;
                ((yu1) obj3).a.getMessagesController().t(message.id, -1, bh3.n(message.peer_id), (String) obj, true);
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i13 = ChatActivityEnterView.X7;
                ((vhc) obj2).a((CharSequence) obj);
                iy1 iy1Var = chatActivityEnterView.F0;
                Editable text = iy1Var != null ? iy1Var.getText() : null;
                chatActivityEnterView.P6 = text != null ? text.toString() : null;
                break;
        }
    }
}
