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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xs8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        kl0 kl0Var;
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
                ji2 ji2Var = (ji2) view;
                int intValue = ((Integer) ji2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.a0;
                boolean z2 = !zArr[intValue];
                zArr[intValue] = z2;
                ji2Var.c(z2, true);
                break;
            case 1:
                ht8 ht8Var = (ht8) obj;
                if (!ht8Var.a) {
                    if (ht8Var.y != 0 || !ht8Var.E) {
                        ht8Var.a(false, true);
                        break;
                    } else {
                        ((Activity) ht8Var.getContext()).startActivityForResult(((MediaProjectionManager) ht8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 2:
                kqc kqcVar = (kqc) obj;
                if (!kqcVar.a) {
                    if (kqcVar.x != 0) {
                        kqcVar.a(false, true);
                        break;
                    } else {
                        ((Activity) kqcVar.getContext()).startActivityForResult(((MediaProjectionManager) kqcVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        break;
                    }
                }
                break;
            case 3:
                ((c19) obj).dismiss();
                break;
            case 4:
                r29 r29Var = (r29) obj;
                ProxyListActivity proxyListActivity = r29Var.s;
                lka lkaVar = r29Var.d;
                z29 z29Var = new z29(null);
                z29Var.e = new fia[3];
                z29Var.f = new grb[2];
                z29Var.s = new s79[3];
                z29Var.E = 1.0f;
                z29Var.F = new float[2];
                z29Var.G = true;
                z29Var.M = new u29(z29Var, (byte) 0);
                z29Var.K = lkaVar;
                proxyListActivity.presentFragment(z29Var);
                break;
            case 5:
                ((i49) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                break;
            case 6:
                xg9 xg9Var = (xg9) obj;
                b61 b61Var = xg9Var.s;
                if (b61Var.e0 && !b61Var.R) {
                    b61Var.setLoading(true);
                    yg9 yg9Var = xg9Var.w;
                    CharSequence text = ((TextView) xg9Var.h.b).getText();
                    byte[] bArr = xg9Var.d.option;
                    String charSequence = xg9Var.n.getText().toString();
                    int i = yg9.r1;
                    yg9Var.F0(text, bArr, charSequence);
                    break;
                }
                break;
            case 7:
                vg9 vg9Var = (vg9) ((hp0) obj).e;
                if (vg9Var != null) {
                    vg9Var.run();
                    break;
                }
                break;
            case 8:
                ((hi9) obj).performClick();
                break;
            case 9:
                bl9 bl9Var = (bl9) obj;
                gn9 gn9Var = bl9Var.h;
                if (gn9Var != null && (kl0Var = bl9Var.f) != null) {
                    xn9 xn9Var = gn9Var.a;
                    if (xn9.A3(kl0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) kl0Var.b;
                        lm9 lm9Var = xn9Var.R3;
                        if (lm9Var != null) {
                            lm9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        xn9Var.g3.O(true);
                        lm9 lm9Var2 = xn9Var.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.h();
                            break;
                        }
                    }
                }
                break;
            case 10:
                oo9 oo9Var = (oo9) obj;
                kl0 kl0Var2 = oo9Var.a;
                if (kl0Var2 != null && (mo9Var = oo9Var.H) != null) {
                    ((tn9) mo9Var).a.p3.m(kl0Var2);
                    break;
                }
                break;
            case 11:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    sy9 sy9Var = saveToGallerySettingsActivity.c;
                    l.put(sy9Var.d, sy9Var);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                break;
            case 12:
                ((wz9) obj).onBackPressed();
                break;
            case 13:
                ((a34) obj).f.a(((Integer) view.getTag(R.id.index_tag)).intValue());
                break;
            case 14:
                ((sh5) obj).dismiss();
                break;
            case 15:
                l1a l1aVar = (l1a) ((my0) obj).d;
                Activity activity = l1aVar.G;
                e eVar = l1aVar.H;
                int i2 = p71.i1;
                if (eVar != null && activity != null) {
                    final p71 p71Var = new p71(b2, activity, z);
                    p71Var.u0 = false;
                    p71Var.t0 = false;
                    int i3 = wtb.d6;
                    p71Var.I(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(wtb.f0(wtb.v0(wtb.i6, p71Var.H0), 1, -1));
                    uub.s(imageView, wtb.Aj, p71Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(R.drawable.ic_layer_close);
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: ss3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b3 = objArr2;
                            p71 p71Var2 = p71Var;
                            switch (b3) {
                                case 0:
                                    p71Var2.dismiss();
                                    break;
                                default:
                                    p71Var2.dismiss();
                                    ns3 q = ns3.q(p71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(es7.e5, new Object[0]);
                                    q.getMessagesStorage().a.b(new js3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    int M = pl.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, sye.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    u8b u8bVar = new u8b(activity, p71Var.a);
                    u8bVar.setStickerNum(9);
                    u8bVar.getImageReceiver().M(1);
                    linearLayout.addView(u8bVar, sye.t(es7.u1, es7.u1, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = wtb.j5;
                    uub.X(textView, i4, null);
                    zt2.q(20.0f, 1, 2131751303, textView, null);
                    linearLayout.addView(textView, sye.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    uub.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(qf6.a0("DownloadedFilesMessage", null, 2131751302, new Object[0]));
                    linearLayout.addView(textView2, sye.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(pl.o());
                    textView3.setText(qf6.M0(2131748440, null));
                    uub.X(textView3, wtb.Ji, null);
                    int M2 = pl.M(8.0f);
                    int i5 = wtb.Fi;
                    int w0 = wtb.w0(null, i5, false);
                    int o = mo2.o(wtb.w0(null, i3, false), es7.E1);
                    fg0 i0 = wtb.i0(M2, M2, M2, M2, w0, o, o);
                    qub M3 = uub.M(i5);
                    qub g = uub.g(i3, es7.E1);
                    textView3.setBackground(i0);
                    uub.j(textView3, i0, M3, g, null);
                    linearLayout.addView(textView3, sye.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(pl.o());
                    textView4.setText(qf6.M0(2131752050, null));
                    uub.X(textView4, i5, null);
                    int M4 = pl.M(8.0f);
                    int o2 = mo2.o(wtb.w0(null, i5, false), es7.E1);
                    fg0 i02 = wtb.i0(M4, M4, M4, M4, 0, o2, o2);
                    qub g2 = uub.g(i5, es7.E1);
                    textView4.setBackground(i02);
                    uub.j(textView4, i02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, sye.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    p71Var.N = nestedScrollView;
                    textView3.setOnClickListener(new jg3(p71Var, eVar, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: ss3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b3 = b2;
                            p71 p71Var2 = p71Var;
                            switch (b3) {
                                case 0:
                                    p71Var2.dismiss();
                                    break;
                                default:
                                    p71Var2.dismiss();
                                    ns3 q = ns3.q(p71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(es7.e5, new Object[0]);
                                    q.getMessagesStorage().a.b(new js3(q, (byte) 2));
                                    break;
                            }
                        }
                    });
                    p71Var.show();
                    break;
                }
                break;
            case 16:
                wt0 wt0Var = ((n1a) obj).d;
                wt0Var.setText("");
                pl.G3(wt0Var);
                break;
            case 17:
                new dq8(((a2a) obj).b, 24, true).show();
                break;
            case 18:
                ((z2a) obj).Q(false);
                break;
            case 19:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                u87 u87Var = secretMediaViewer.g0;
                if (u87Var != null) {
                    TLRPC.Message message = u87Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        gk5 gk5Var = secretMediaViewer.r;
                        if (!gk5Var.W) {
                            secretMediaViewer.m();
                            break;
                        } else {
                            gk5Var.f(true);
                            break;
                        }
                    }
                }
                break;
            case 20:
                n7a n7aVar = (n7a) obj;
                if (n7aVar.R1 instanceof TLRPC.User) {
                    b61 b61Var2 = n7aVar.Y1;
                    if (!b61Var2.R) {
                        b61Var2.setLoading(true);
                        n7aVar.T0((TLRPC.User) n7aVar.R1, null, null);
                        break;
                    }
                }
                break;
            case 21:
                Runnable runnable = ((h8a) obj).e;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 22:
                s9a s9aVar = (s9a) obj;
                xj xjVar = s9aVar.u1.a;
                xj xjVar2 = xj.b;
                if (xjVar == xjVar2) {
                    xjVar2 = xj.a;
                }
                s9aVar.z0(wj.j(0L, xjVar2), true, false, true);
                s9aVar.i1.setText("");
                break;
            case 23:
                SessionsActivity sessionsActivity = ((lga) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                        mb1.j0(sessionsActivity.getParentActivity(), 2, new jga(sessionsActivity));
                        break;
                    } else {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        break;
                    }
                }
                break;
            case 24:
                hka hkaVar = (hka) ((dy3) obj).w;
                ArrayList arrayList = hkaVar.s;
                if (!arrayList.isEmpty()) {
                    hkaVar.r = TextUtils.join(" ", arrayList).toString();
                    hkaVar.n = false;
                    hkaVar.d();
                    hkaVar.x = null;
                    if (hkaVar.b != 0) {
                        hkaVar.b = (byte) 0;
                        gka gkaVar = hkaVar.I;
                        if (gkaVar != null) {
                            ((xi3) gkaVar).f(0);
                            break;
                        }
                    }
                }
                break;
            case 25:
                e eVar2 = ((gna) obj).f.y1;
                if (eVar2 != null && eVar2.getParentLayout() != null) {
                    ((ActionBarLayout) eVar2.getParentLayout()).p();
                    break;
                }
                break;
            case 26:
                ((d1a) obj).run();
                break;
            case 27:
                zoa zoaVar = (zoa) obj;
                if (zoaVar.d != null) {
                    int intValue2 = ((Integer) view.getTag()).intValue();
                    woa woaVar = zoaVar.d;
                    int i6 = zoaVar.c[intValue2];
                    u87 u87Var2 = zoaVar.b[intValue2];
                    uj4 uj4Var = ((sj4) ((ap3) woaVar).b).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = uj4.t0;
                    uj4Var.e(i6, zoaVar, u87Var2, intValue2);
                    break;
                }
                break;
            case 28:
                era eraVar = (era) obj;
                if (!eraVar.y.f && eraVar.E.f) {
                    if (!eraVar.x.f) {
                        if (eraVar.c == dra.b) {
                            pl.C3(4.0f, eraVar, null);
                            break;
                        }
                    } else {
                        bra braVar = eraVar.a;
                        int i7 = eraVar.b;
                        d6 d6Var = braVar.k0;
                        if (d6Var != null) {
                            d6Var.b(i7);
                            break;
                        }
                    }
                }
                break;
            default:
                ((ywa) obj).dismiss();
                break;
        }
    }
}
