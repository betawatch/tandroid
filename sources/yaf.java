// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class yaf {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");
    public static zzf b;
    public static WeakReference c;
    public static String d;
    public static WeakReference e;

    public static void a(waf wafVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        String M0;
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(v6f.F(nm.M(14.0f)));
        arrayList.add(v6f.v(fj6.M0(i, null)));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            bxb bxbVar = (bxb) obj;
            int i3 = bxbVar.participants_count;
            if (i3 > 0) {
                M0 = fj6.H(',', str, i3);
            } else {
                M0 = fj6.M0(qe2.V(bxbVar) ? 2131752247 : 2131748244, null);
            }
            arrayList.add(vaf.i(bxbVar, bxbVar.title, M0, wafVar.j == (-bxbVar.id)));
        }
    }

    public static void b(waf wafVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        Activity activity = wafVar.a;
        ule uleVar = wafVar.f;
        sn8 sn8Var = new sn8(activity, (byte) 28);
        sn8Var.setClipChildren(false);
        irc ircVar = wafVar.e.backdrop;
        int[] c2 = ircVar == null ? cw4.c(0) : new int[]{ircVar.center_color | (-16777216), ircVar.edge_color | (-16777216), ircVar.pattern_color | (-16777216), ircVar.text_color | (-16777216)};
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{c2[0], c2[1]});
        gradientDrawable.setShape(1);
        TextView textView = new TextView(activity);
        textView.setText("@");
        textView.setTextColor(-1);
        textView.setTypeface(nm.r1("fonts/username.ttf"));
        textView.setTextSize(1, 28.6f);
        textView.setGravity(17);
        textView.setPadding(0, 0, 0, nm.M(4.0f));
        textView.setBackground(gradientDrawable);
        sn8Var.addView(textView, euh.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(R.drawable.msg_arrowright);
        imageView.setColorFilter(new PorterDuffColorFilter(yle.q1(0.5f, yle.u0(yle.s6, uleVar)), PorterDuff.Mode.SRC_IN));
        sn8Var.addView(imageView, euh.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(28.0f));
        if (tLObject == null) {
            cg0Var.setImageDrawable(m(activity, uleVar));
        } else {
            sd0 sd0Var = new sd0((ule) null);
            sd0Var.q(tLObject);
            cg0Var.g(tLObject, sd0Var);
        }
        sn8Var.addView(cg0Var, euh.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, activity);
        ze zeVar = alertDialog$Builder.a;
        zeVar.P0 = -1.0f;
        zeVar.Z = sn8Var;
        zeVar.V = str;
        zeVar.X = nm.X2(str2);
        alertDialog$Builder.j(fj6.M0(2131746276, null), new hv9((Object) wafVar, (Object) runnable, (byte) 29));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        sy3 sy3Var = alertDialog$Builder.o().n;
        if (sy3Var == null || !(sy3Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) sy3Var.getLayoutParams()).topMargin -= nm.M(2.33f);
        sy3Var.requestLayout();
    }

    public static void c(int i, String str, xv4 xv4Var, am0 am0Var) {
        c F = c.F(i);
        if (F.R()) {
            ka5 D = F.D();
            pg pgVar = new pg((Object) D, (Object) xv4Var, i, (Object) str, (Object) r9, (Object) am0Var, (byte) 15);
            Runnable[] runnableArr = {pgVar};
            ArrayList arrayList = D.d;
            if (!arrayList.contains(pgVar)) {
                arrayList.add(pgVar);
            }
            runnableArr[0].run();
            return;
        }
        u4d u4dVar = F.e;
        if (u4dVar != null) {
            return;
        }
        wcb wcbVar = new wcb((byte) 3, i, (Object) F, (Object) xv4Var, (Object) am0Var, str);
        if (u4dVar != null) {
            wcbVar.run();
            return;
        }
        F.w.add(wcbVar);
        if (F.D == -1) {
            F.o0();
        }
    }

    public static zzf d(final int i, dz0 dz0Var) {
        zzf zzfVar = b;
        if (zzfVar != null && ((WeakReference) zzfVar.b).get() == dz0Var) {
            return b;
        }
        final zzf zzfVar2 = new zzf(dz0Var);
        b = zzfVar2;
        final byte b2 = 0;
        ConnectionsManager.getInstance(i).sendRequest(new fsd(), new RequestDelegate() { // from class: qaf
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b3 = b2;
                final int i2 = i;
                final zzf zzfVar3 = zzfVar2;
                switch (b3) {
                    case 0:
                        final byte b4 = 0;
                        nm.h3(new Runnable() { // from class: saf
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                int i3 = i2;
                                zzf zzfVar4 = zzfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b5) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) zzfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof k2d) {
                                                    arrayList.add((k2d) obj);
                                                }
                                            }
                                            mk7.w1(i3).o4(arrayList, false);
                                            jaf jafVar = (jaf) zzfVar4.e;
                                            if (jafVar != null) {
                                                jafVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) zzfVar4.d;
                                        if (tLObject2 instanceof odd) {
                                            arrayList3.addAll(((odd) tLObject2).chats);
                                            mk7.w1(i3).h4(arrayList3, false);
                                            jaf jafVar2 = (jaf) zzfVar4.e;
                                            if (jafVar2 != null) {
                                                jafVar2.run();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 1;
                        nm.h3(new Runnable() { // from class: saf
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                zzf zzfVar4 = zzfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) zzfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof k2d) {
                                                    arrayList.add((k2d) obj);
                                                }
                                            }
                                            mk7.w1(i3).o4(arrayList, false);
                                            jaf jafVar = (jaf) zzfVar4.e;
                                            if (jafVar != null) {
                                                jafVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) zzfVar4.d;
                                        if (tLObject2 instanceof odd) {
                                            arrayList3.addAll(((odd) tLObject2).chats);
                                            mk7.w1(i3).h4(arrayList3, false);
                                            jaf jafVar2 = (jaf) zzfVar4.e;
                                            if (jafVar2 != null) {
                                                jafVar2.run();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        final byte b3 = 1;
        ConnectionsManager.getInstance(i).sendRequest(new ntd(), new RequestDelegate() { // from class: qaf
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b32 = b3;
                final int i2 = i;
                final zzf zzfVar3 = zzfVar2;
                switch (b32) {
                    case 0:
                        final byte b4 = 0;
                        nm.h3(new Runnable() { // from class: saf
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b4;
                                int i3 = i2;
                                zzf zzfVar4 = zzfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) zzfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof k2d) {
                                                    arrayList.add((k2d) obj);
                                                }
                                            }
                                            mk7.w1(i3).o4(arrayList, false);
                                            jaf jafVar = (jaf) zzfVar4.e;
                                            if (jafVar != null) {
                                                jafVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) zzfVar4.d;
                                        if (tLObject2 instanceof odd) {
                                            arrayList3.addAll(((odd) tLObject2).chats);
                                            mk7.w1(i3).h4(arrayList3, false);
                                            jaf jafVar2 = (jaf) zzfVar4.e;
                                            if (jafVar2 != null) {
                                                jafVar2.run();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b5 = 1;
                        nm.h3(new Runnable() { // from class: saf
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b52 = b5;
                                int i3 = i2;
                                zzf zzfVar4 = zzfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b52) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) zzfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof k2d) {
                                                    arrayList.add((k2d) obj);
                                                }
                                            }
                                            mk7.w1(i3).o4(arrayList, false);
                                            jaf jafVar = (jaf) zzfVar4.e;
                                            if (jafVar != null) {
                                                jafVar.run();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) zzfVar4.d;
                                        if (tLObject2 instanceof odd) {
                                            arrayList3.addAll(((odd) tLObject2).chats);
                                            mk7.w1(i3).h4(arrayList3, false);
                                            jaf jafVar2 = (jaf) zzfVar4.e;
                                            if (jafVar2 != null) {
                                                jafVar2.run();
                                                break;
                                            }
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        return zzfVar2;
    }

    public static String e(TLObject tLObject) {
        return tLObject instanceof k2d ? faf.r((k2d) tLObject) : tLObject instanceof bxb ? ((bxb) tLObject).title : fj6.M0(2131750396, null);
    }

    public static TL_wallet.nftItem f(int i, String str) {
        c F = c.F(i);
        if (TextUtils.isEmpty(str) || !F.R()) {
            return null;
        }
        ArrayList arrayList = F.D().a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
            if (str.equalsIgnoreCase(l(i, nftitem))) {
                return nftitem;
            }
        }
        return null;
    }

    public static void g(Activity activity, int i, xv4 xv4Var, String str, dbd dbdVar, ule uleVar) {
        WeakReference weakReference = e;
        waf wafVar = weakReference == null ? null : (waf) weakReference.get();
        if (wafVar != null && wafVar.c == xv4Var && wafVar.l) {
            return;
        }
        zzf d2 = d(i, xv4Var);
        waf wafVar2 = new waf(activity, i, xv4Var, str, dbdVar, uleVar);
        wafVar2.a(d2);
        d2.e = new jaf(wafVar2, d2, (byte) 1);
        e = new WeakReference(wafVar2);
        xaf xafVar = new xaf(wafVar2);
        wafVar2.n = new jaf(wafVar2, xafVar, (byte) 2);
        wafVar2.m = new raf(xafVar, (byte) 0);
        wafVar2.l = true;
        xafVar.setOnDismissListener(new jk8(wafVar2, (byte) 15));
        wafVar2.o = new v41(xafVar.c, wafVar2.f);
        xafVar.show();
    }

    public static String h(int i, TLObject tLObject) {
        if (tLObject == null) {
            return fj6.M0(2131750392, null);
        }
        if ((tLObject instanceof k2d) && ((k2d) tLObject).id == t9f.h(i).e()) {
            return fj6.M0(2131750393, null);
        }
        return "**" + e(tLObject) + "**";
    }

    public static void i(int i, xv4 xv4Var, String str, long j, String str2) {
        if (!xv4Var.L) {
            xv4Var.k1.assigned_to = mk7.w1(i).C1(j);
            xv4Var.k1 = xv4Var.k1;
            xv4Var.l1.run();
            c0 c0Var = new c0(xv4Var, i, (byte) 1);
            mxd mxdVar = new mxd();
            s5c s5cVar = new s5c();
            s5cVar.username = str;
            mxdVar.collectible = s5cVar;
            ConnectionsManager.getInstance(i).sendRequest(mxdVar, new c95(c0Var, (byte) 2));
        }
        h50.w(str2, k(), R.raw.contact_check, 36);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0096, code lost:
    
        if (r6.equals("WALLET_UNLOCK_FAILED") == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(v41 v41Var, String str) {
        String M0;
        if (c.P(str)) {
            return;
        }
        if (str != null) {
            char c2 = 0;
            if (!str.startsWith("FLOOD_WAIT_")) {
                switch (str.hashCode()) {
                    case -783781934:
                        break;
                    case -530436904:
                        if (str.equals("WALLET_SEND_UNCERTAIN")) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -351457906:
                        if (str.equals("WALLET_SEND_FAILED")) {
                            c2 = 2;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 86960902:
                        if (str.equals("WALLET_TRANSFER_SEND_FAILED")) {
                            c2 = 3;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 239979146:
                        if (str.equals("WALLET_UNSUPPORTED_SEND_MODE")) {
                            c2 = 4;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 319640795:
                        if (str.equals("ASSIGN_OWNER_INVALID")) {
                            c2 = 5;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 880334963:
                        if (str.equals("COLLECTIBLE_NFT_NOT_OWNED")) {
                            c2 = 6;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1119911759:
                        if (str.equals("USERNAMES_ACTIVE_TOO_MUCH")) {
                            c2 = 7;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1149363434:
                        if (str.equals("WALLET_UNAVAILABLE")) {
                            c2 = '\b';
                            break;
                        }
                        c2 = 65535;
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                switch (c2) {
                    case 0:
                        M0 = fj6.M0(2131742531, null);
                        break;
                    case 1:
                        M0 = fj6.M0(2131749492, null);
                        break;
                    case 2:
                    case 3:
                        M0 = fj6.M0(2131749493, null);
                        break;
                    case 4:
                        M0 = fj6.M0(2131749488, null);
                        break;
                    case 5:
                        M0 = fj6.M0(2131750411, null);
                        break;
                    case 6:
                        M0 = fj6.M0(2131750412, null);
                        break;
                    case 7:
                        M0 = fj6.M0(2131743088, null);
                        break;
                    case '\b':
                        M0 = fj6.M0(2131750410, null);
                        break;
                    default:
                        M0 = v41.W(str);
                        break;
                }
            } else {
                M0 = fj6.a0(null, null, 2131750604, fj6.z(Utilities.A(str).intValue()));
            }
        } else {
            M0 = fj6.M0(2131743294, null);
        }
        v41Var.t(M0, null).j();
    }

    public static v41 k() {
        WeakReference weakReference = e;
        waf wafVar = weakReference == null ? null : (waf) weakReference.get();
        if (wafVar != null && wafVar.l) {
            return wafVar.o;
        }
        WeakReference weakReference2 = c;
        dz0 dz0Var = weakReference2 != null ? (dz0) weakReference2.get() : null;
        return (dz0Var == null || !dz0Var.isShowing() || dz0Var.L) ? v41.Y() : new v41(dz0Var.c, dz0Var.K0);
    }

    public static String l(int i, TL_wallet.nftItem nftitem) {
        if (nftitem != null && nftitem.gift == null && !TextUtils.isEmpty(nftitem.name)) {
            if (!c.b(nftitem.collection_address, ConnectionsManager.getInstance(i).isTestBackend() ? "UQDZHFndpcOMMeX14z5DRzIZcPtij2Apq13d_jysAJHnip7J" : "UQCA14o1-VWhS2efqoh_9M1b_A9DtKTuoqfmkn83AbJzwi4n")) {
                return null;
            }
            Matcher matcher = a.matcher(nftitem.name.trim());
            if (matcher.matches()) {
                return matcher.group(1);
            }
        }
        return null;
    }

    public static wo2 m(Context context, ule uleVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.u0(yle.E7, uleVar), yle.u0(yle.F7, uleVar)});
        gradientDrawable.setShape(1);
        wo2 wo2Var = new wo2(gradientDrawable, context.getResources().getDrawable(R.drawable.filled_wallet).mutate());
        int M = nm.M(24.0f);
        int M2 = nm.M(24.0f);
        wo2Var.e = M;
        wo2Var.f = M2;
        return wo2Var;
    }
}
