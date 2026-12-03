// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.media.projection.MediaProjectionManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ws8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jl0 jl0Var;
        mo9 mo9Var;
        byte b = this.a;
        boolean z = false;
        Object[] objArr = 0;
        final byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                ii2 ii2Var = (ii2) view;
                int intValue = ((Integer) ii2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.a0;
                boolean z2 = !zArr[intValue];
                zArr[intValue] = z2;
                ii2Var.c(z2, true);
                break;
            case 1:
                gt8 gt8Var = (gt8) obj;
                if (!gt8Var.a) {
                    if (gt8Var.y != 0 || !gt8Var.E) {
                        gt8Var.a(false, true);
                        break;
                    } else {
                        ((Activity) gt8Var.getContext()).startActivityForResult(((MediaProjectionManager) gt8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 2:
                jqc jqcVar = (jqc) obj;
                if (!jqcVar.a) {
                    if (jqcVar.x != 0) {
                        jqcVar.a(false, true);
                        break;
                    } else {
                        ((Activity) jqcVar.getContext()).startActivityForResult(((MediaProjectionManager) jqcVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 3:
                ((b19) obj).dismiss();
                break;
            case 4:
                q29 q29Var = (q29) obj;
                ProxyListActivity proxyListActivity = q29Var.s;
                kka kkaVar = q29Var.d;
                y29 y29Var = new y29(null);
                y29Var.e = new eia[3];
                y29Var.f = new frb[2];
                y29Var.s = new r79[3];
                y29Var.E = 1.0f;
                y29Var.F = new float[2];
                y29Var.G = true;
                y29Var.M = new t29(y29Var, (byte) 0);
                y29Var.K = kkaVar;
                proxyListActivity.presentFragment(y29Var);
                break;
            case 5:
                ((h49) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                break;
            case 6:
                wg9 wg9Var = (wg9) obj;
                a61 a61Var = wg9Var.s;
                if (a61Var.e0 && !a61Var.R) {
                    a61Var.setLoading(true);
                    xg9 xg9Var = wg9Var.w;
                    CharSequence text = ((TextView) wg9Var.h.b).getText();
                    byte[] bArr = wg9Var.d.option;
                    String charSequence = wg9Var.n.getText().toString();
                    int i = xg9.r1;
                    xg9Var.F0(text, bArr, charSequence);
                    break;
                }
                break;
            case 7:
                ug9 ug9Var = (ug9) ((gp0) obj).e;
                if (ug9Var != null) {
                    ug9Var.run();
                    break;
                }
                break;
            case 8:
                ((gi9) obj).performClick();
                break;
            case 9:
                al9 al9Var = (al9) obj;
                gn9 gn9Var = al9Var.h;
                if (gn9Var != null && (jl0Var = al9Var.f) != null) {
                    xn9 xn9Var = gn9Var.a;
                    if (xn9.A3(jl0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) jl0Var.b;
                        km9 km9Var = xn9Var.R3;
                        if (km9Var != null) {
                            km9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        xn9Var.g3.O(true);
                        km9 km9Var2 = xn9Var.R3;
                        if (km9Var2 != null) {
                            km9Var2.h();
                            break;
                        }
                    }
                }
                break;
            case 10:
                oo9 oo9Var = (oo9) obj;
                jl0 jl0Var2 = oo9Var.a;
                if (jl0Var2 != null && (mo9Var = oo9Var.H) != null) {
                    ((tn9) mo9Var).a.p3.m(jl0Var2);
                    break;
                }
                break;
            case 11:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    ry9 ry9Var = saveToGallerySettingsActivity.c;
                    l.put(ry9Var.d, ry9Var);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                break;
            case 12:
                ((vz9) obj).onBackPressed();
                break;
            case 13:
                ((z24) obj).f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            case 14:
                ((qh5) obj).dismiss();
                break;
            case 15:
                k1a k1aVar = (k1a) ((ly0) obj).d;
                Activity activity = k1aVar.G;
                e eVar = k1aVar.H;
                int i2 = o71.i1;
                if (eVar != null && activity != null) {
                    final o71 o71Var = new o71(b2, activity, z);
                    o71Var.u0 = false;
                    o71Var.t0 = false;
                    int i3 = wtb.d6;
                    o71Var.I(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(wtb.f0(wtb.v0(wtb.i6, o71Var.H0), 1, -1));
                    uub.s(imageView, wtb.Aj, o71Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(R.drawable.ic_layer_close);
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: rs3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b3 = objArr2;
                            o71 o71Var2 = o71Var;
                            switch (b3) {
                                case 0:
                                    o71Var2.dismiss();
                                    break;
                                default:
                                    o71Var2.dismiss();
                                    ms3 q = ms3.q(o71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(ds7.e5, new Object[0]);
                                    q.getMessagesStorage().a.c(new is3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    int M = ol.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, sye.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    t8b t8bVar = new t8b(activity, o71Var.a);
                    t8bVar.setStickerNum(9);
                    t8bVar.getImageReceiver().M(1);
                    linearLayout.addView(t8bVar, sye.t(ds7.u1, ds7.u1, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = wtb.j5;
                    uub.X(textView, i4, null);
                    wt2.r(20.0f, 1, 2131751303, textView, null);
                    linearLayout.addView(textView, sye.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    uub.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(of6.a0("DownloadedFilesMessage", null, 2131751302, new Object[0]));
                    linearLayout.addView(textView2, sye.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(ol.o());
                    textView3.setText(of6.M0(2131748440, null));
                    uub.X(textView3, wtb.Ji, null);
                    int M2 = ol.M(8.0f);
                    int i5 = wtb.Fi;
                    int w0 = wtb.w0(null, i5, false);
                    int o = lo2.o(wtb.w0(null, i3, false), ds7.E1);
                    eg0 i0 = wtb.i0(M2, M2, M2, M2, w0, o, o);
                    qub M3 = uub.M(i5);
                    qub g = uub.g(i3, ds7.E1);
                    textView3.setBackground(i0);
                    uub.j(textView3, i0, M3, g, null);
                    linearLayout.addView(textView3, sye.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(ol.o());
                    textView4.setText(of6.M0(2131752050, null));
                    uub.X(textView4, i5, null);
                    int M4 = ol.M(8.0f);
                    int o2 = lo2.o(wtb.w0(null, i5, false), ds7.E1);
                    eg0 i02 = wtb.i0(M4, M4, M4, M4, 0, o2, o2);
                    qub g2 = uub.g(i5, ds7.E1);
                    textView4.setBackground(i02);
                    uub.j(textView4, i02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, sye.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    o71Var.N = nestedScrollView;
                    textView3.setOnClickListener(new ig3(o71Var, eVar, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: rs3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b3 = b2;
                            o71 o71Var2 = o71Var;
                            switch (b3) {
                                case 0:
                                    o71Var2.dismiss();
                                    break;
                                default:
                                    o71Var2.dismiss();
                                    ms3 q = ms3.q(o71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(ds7.e5, new Object[0]);
                                    q.getMessagesStorage().a.c(new is3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    o71Var.show();
                    break;
                }
                break;
            case 16:
                vt0 vt0Var = ((m1a) obj).d;
                vt0Var.setText("");
                ol.F3(vt0Var);
                break;
            case 17:
                new cq8(((z1a) obj).b, 24, true).show();
                break;
            case 18:
                ((y2a) obj).Q(false);
                break;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                s87 s87Var = secretMediaViewer.g0;
                if (s87Var != null) {
                    TLRPC.Message message = s87Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        ek5 ek5Var = secretMediaViewer.r;
                        if (!ek5Var.W) {
                            secretMediaViewer.m();
                            break;
                        } else {
                            ek5Var.f(true);
                            break;
                        }
                    }
                }
                break;
            case 20:
                m7a m7aVar = (m7a) obj;
                if (m7aVar.R1 instanceof TLRPC.User) {
                    a61 a61Var2 = m7aVar.Y1;
                    if (!a61Var2.R) {
                        a61Var2.setLoading(true);
                        m7aVar.T0((TLRPC.User) m7aVar.R1, null, null);
                        break;
                    }
                }
                break;
            case 21:
                Runnable runnable = ((g8a) obj).e;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 22:
                r9a r9aVar = (r9a) obj;
                wj wjVar = r9aVar.u1.a;
                wj wjVar2 = wj.b;
                if (wjVar == wjVar2) {
                    wjVar2 = wj.a;
                }
                r9aVar.z0(vj.j(0L, wjVar2), true, false, true);
                r9aVar.i1.setText("");
                break;
            case 23:
                SessionsActivity sessionsActivity = ((kga) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                        lb1.j0(sessionsActivity.getParentActivity(), 2, new iga(sessionsActivity));
                        break;
                    } else {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        break;
                    }
                }
                break;
            case 24:
                gka gkaVar = (gka) ((cy3) obj).w;
                ArrayList arrayList = gkaVar.s;
                if (!arrayList.isEmpty()) {
                    gkaVar.r = TextUtils.join(" ", arrayList).toString();
                    gkaVar.n = false;
                    gkaVar.d();
                    gkaVar.x = null;
                    if (gkaVar.b != 0) {
                        gkaVar.b = (byte) 0;
                        fka fkaVar = gkaVar.I;
                        if (fkaVar != null) {
                            ((wi3) fkaVar).f(0);
                            break;
                        }
                    }
                }
                break;
            case 25:
                e eVar2 = ((ena) obj).f.y1;
                if (eVar2 != null && eVar2.getParentLayout() != null) {
                    ((ActionBarLayout) eVar2.getParentLayout()).p();
                    break;
                }
                break;
            case 26:
                ((e1a) obj).run();
                break;
            case 27:
                yoa yoaVar = (yoa) obj;
                if (yoaVar.d != null) {
                    int intValue2 = ((Integer) view.getTag()).intValue();
                    voa voaVar = yoaVar.d;
                    int i6 = yoaVar.c[intValue2];
                    s87 s87Var2 = yoaVar.b[intValue2];
                    tj4 tj4Var = ((rj4) ((zo3) voaVar).b).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = tj4.t0;
                    tj4Var.e(i6, yoaVar, s87Var2, intValue2);
                    break;
                }
                break;
            case 28:
                dra draVar = (dra) obj;
                if (!draVar.y.f) {
                    if (!draVar.x.f) {
                        if (draVar.c == cra.b) {
                            ol.B3(4.0f, draVar, null);
                            break;
                        }
                    } else {
                        ara araVar = draVar.a;
                        byte b3 = draVar.b;
                        d6 d6Var = araVar.k0;
                        if (d6Var != null) {
                            d6Var.b(b3);
                            break;
                        }
                    }
                }
                break;
            default:
                ((xwa) obj).dismiss();
                break;
        }
    }
}
