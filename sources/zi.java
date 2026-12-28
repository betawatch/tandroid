// default package

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URLDecoder;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.c0;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zi(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0118 A[Catch: Exception -> 0x0172, TRY_LEAVE, TryCatch #10 {Exception -> 0x0172, blocks: (B:37:0x0112, B:39:0x0118, B:43:0x015e, B:42:0x0157, B:49:0x014f, B:47:0x012a), top: B:36:0x0112, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        cnc cncVar;
        String sb;
        jr5 jr5Var;
        jr5 jr5Var2;
        File o0;
        String str2;
        File file;
        Throwable th;
        FileOutputStream fileOutputStream;
        int i2 = 0;
        cnc cncVar2 = null;
        r10 = null;
        FileOutputStream fileOutputStream2 = null;
        int i3 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                zm3 zm3Var = (zm3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    xx7.n(b6f.w0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                if (u41.a(zm3Var)) {
                    u41.z(zm3Var, i4, 0, null).j();
                    return;
                }
                return;
            case 1:
                l lVar = (l) this.b;
                String str3 = (String) this.c;
                ay ayVar = lVar.O;
                if (lVar.P == null || lVar.y0[0].c.I == null) {
                    return;
                }
                if (i != 0) {
                    if (i != 1 || str3 == null) {
                        return;
                    }
                    if (str3.startsWith("mailto:")) {
                        str3 = str3.substring(7);
                    } else if (str3.startsWith("tel:")) {
                        str3 = str3.substring(4);
                    }
                    nm.g(str3);
                    return;
                }
                int lastIndexOf = str3.lastIndexOf(35);
                if (lastIndexOf != -1) {
                    boolean isEmpty = TextUtils.isEmpty(lVar.y0[0].c.I.cached_page.url);
                    k[] kVarArr = lVar.y0;
                    String lowerCase = !isEmpty ? kVarArr[0].c.I.cached_page.url.toLowerCase() : kVarArr[0].c.I.url.toLowerCase();
                    try {
                        str = URLDecoder.decode(str3.substring(lastIndexOf + 1), "UTF-8");
                    } catch (Exception unused) {
                        str = "";
                    }
                    if (str3.toLowerCase().contains(lowerCase)) {
                        if (!TextUtils.isEmpty(str)) {
                            lVar.T(str, true);
                            return;
                        }
                        tb6 tb6Var = lVar.y0[0].d;
                        if (ayVar != null) {
                            i2 = nm.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        tb6Var.g1(i3, i2);
                        lVar.j(null);
                        return;
                    }
                }
                e21.u(lVar.P, str3);
                return;
            case 2:
                dh1 dh1Var = (dh1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    e21.q(dh1Var.a.n.getParentActivity(), str4, true);
                    return;
                }
                if (i == 1) {
                    if (str4.startsWith("mailto:")) {
                        str4 = str4.substring(7);
                    } else if (str4.startsWith("tel:")) {
                        str4 = str4.substring(4);
                    }
                    nm.g(str4);
                    return;
                }
                return;
            case 3:
                yv1 yv1Var = (yv1) this.b;
                String str5 = (String) this.c;
                nm.g(str5);
                u41.b0(yv1Var).i(ki6.a0(null, null, 2131750807, str5)).j();
                return;
            case 4:
                ((y53) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                ae3 ae3Var = (ae3) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    ul4 ul4Var = ((rl4) ae3Var.b).w;
                    SpannableStringBuilder[] spannableStringBuilderArr = ul4.w0;
                    ul4Var.g(str6);
                    return;
                } else {
                    if (i == 1) {
                        if (str6.startsWith("mailto:")) {
                            str6 = str6.substring(7);
                        } else if (str6.startsWith("tel:")) {
                            str6 = str6.substring(4);
                        }
                        nm.g(str6);
                        return;
                    }
                    return;
                }
            case 6:
                rf5 rf5Var = (rf5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                mg5 mg5Var = rf5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    mg5Var.m5 = num;
                    mg5Var.H1(true, true);
                    mg5Var.m5 = null;
                    nm.h3(new k23((Object) rf5Var, intValue, (byte) 15));
                    return;
                }
                return;
            case 7:
                u98 u98Var = (u98) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                u98Var.getClass();
                cnc cncVar3 = new cnc();
                rnc rncVar = (rnc) arrayList3.get(i);
                cncVar3.type = rncVar;
                if (!u98.w1(rncVar)) {
                    if (u98.v1(cncVar3.type)) {
                        cncVar = new cnc();
                        cncVar.type = rnc.a;
                    }
                    u98Var.P1(cncVar3, cncVar2, new ArrayList(), cncVar2 != null);
                    return;
                }
                cncVar3.selfie_required = true;
                cncVar3.translation_required = true;
                cncVar = new cnc();
                cncVar.type = rnc.r;
                cncVar2 = cncVar3;
                cncVar3 = cncVar;
                u98Var.P1(cncVar3, cncVar2, new ArrayList(), cncVar2 != null);
                return;
            case 8:
                zf8 zf8Var = (zf8) this.b;
                mm mmVar = (mm) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", mmVar.c(false)));
                        if (nm.H3()) {
                            Toast.makeText(zf8Var.r1.getParentActivity(), ki6.M0(2131743643, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((vy8) this.b).a((Context) this.c, i);
                return;
            case 10:
                px9 px9Var = (px9) this.b;
                switch (((dm9) this.c).a) {
                    case 4:
                        kfg.b.b(i == 0 ? mx9.b : mx9.c);
                        break;
                    case 5:
                        kfg.c.b(jx9.values()[i]);
                        break;
                    case 6:
                        kfg.d.b(i == 0 ? kx9.b : kx9.c);
                        break;
                    default:
                        ky5 ky5Var = kfg.e;
                        int i6 = px9.d[i];
                        synchronized (ky5Var) {
                            ky5Var.b = i6;
                            ky5Var.a = true;
                            fka.a.edit().putInt("round_video_video_bitrate", i6).apply();
                            break;
                        }
                }
                ((t40) px9Var.c).f();
                return;
            case 11:
                lha lhaVar = (lha) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new u41(lhaVar.c, null).i(ki6.M0(2131743643, null)).j();
                return;
            case 12:
                ela elaVar = (ela) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = elaVar.g;
                ArrayList arrayList5 = elaVar.c;
                if (i != 0) {
                    dla dlaVar = new dla();
                    dlaVar.a = i - 1;
                    dlaVar.b = arrayList4;
                    arrayList5.add(dlaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(dlaVar.a);
                    } else {
                        StringBuilder l = h50.l(string, "|");
                        l.append(dlaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = h50.l(sb, ",");
                        l2.append(Math.round(((cla) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((cla) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    dla dlaVar2 = (dla) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(dlaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < dlaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        cla claVar = (cla) dlaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(claVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(claVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((dlaVar2.c / elaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                f98 f98Var = (f98) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    ((uqa) f98Var.b).f1(str7);
                    return;
                }
                if (i == 1) {
                    if (str7.startsWith("mailto:")) {
                        str7 = str7.substring(7);
                    } else if (str7.startsWith("tel:")) {
                        str7 = str7.substring(4);
                    }
                    nm.g(str7);
                    return;
                }
                return;
            case 14:
                ysa ysaVar = (ysa) this.c;
                ArrayList arrayList6 = (ArrayList) this.b;
                Activity parentActivity = ysaVar.getParentActivity();
                if (parentActivity instanceof LaunchActivity) {
                    ((LaunchActivity) parentActivity).P0(((Integer) arrayList6.get(i)).intValue());
                    return;
                }
                return;
            default:
                c0 c0Var = (c0) this.b;
                zie zieVar = (zie) this.c;
                ThemeActivity themeActivity = c0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (zieVar.J == null) {
                            themeActivity.getMessagesController().Q4(zieVar, null);
                            yv7.e().k(yv7.B4, zieVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + zieVar.J.slug;
                        themeActivity.showDialog(new rma(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            jr5Var = ((e) themeActivity).parentLayout;
                            if (jr5Var != null) {
                                aje.q(zieVar, true, false);
                                jr5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) jr5Var2).W(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), zieVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new zle(zieVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.V = ki6.M0(2131751407, "DeleteThemeTitle");
                            alertDialog$Builder.a.X = ki6.M0(2131751408, "DeleteThemeAlert");
                            alertDialog$Builder.j(ki6.M0(2131751521, "Delete"), new dx9((Object) c0Var, (Object) zieVar, (byte) 17));
                            alertDialog$Builder.g(ki6.M0(2131752532, "Cancel"), null);
                            ze zeVar = alertDialog$Builder.a;
                            themeActivity.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (zieVar.b == null && zieVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = aje.Zl;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(g0i.c(i10));
                            sb3.append("=");
                            sb3.append(iArr[i10]);
                            sb3.append("\n");
                        }
                        o0 = new File(a.h(), "default_theme.attheme");
                        try {
                            try {
                                try {
                                    fileOutputStream = new FileOutputStream(o0);
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Exception e3) {
                            tg4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(nm.k1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            tg4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = zieVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(og4.B(4), og4.s(str2));
                            if (nm.E(o0, file)) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream2 = fileOutputStream;
                            if (fileOutputStream2 == null) {
                                throw th;
                            }
                            try {
                                fileOutputStream2.close();
                                throw th;
                            } catch (Exception e5) {
                                tg4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = zieVar.d;
                        o0 = str9 != null ? aje.o0(str9) : new File(zieVar.b);
                    }
                    str2 = zieVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(og4.B(4), og4.s(str2));
                    try {
                        if (nm.E(o0, file)) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/xml");
                        if (Build.VERSION.SDK_INT >= 24) {
                            try {
                                Activity parentActivity2 = themeActivity.getParentActivity();
                                StringBuilder sb4 = new StringBuilder();
                                a.d();
                                sb4.append("org.telegram.messenger.beta");
                                sb4.append(".provider");
                                intent.putExtra("android.intent.extra.STREAM", FileProvider.c(parentActivity2, sb4.toString(), file));
                                intent.setFlags(1);
                            } catch (Exception unused2) {
                                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                            }
                        } else {
                            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                        }
                        themeActivity.startActivityForResult(Intent.createChooser(intent, ki6.M0(2131745015, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        tg4.g(e6, true);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ zi(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
