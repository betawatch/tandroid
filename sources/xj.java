// default package

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.util.Collection;
import j$.util.stream.Collectors;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.LongFunction;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class xj {
    public static final Pattern a = Pattern.compile("^([a-zA-Z][a-zA-Z0-9+\\-.]*://)?([a-zA-Z0-9\\-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/[^\\s]*)?$");

    public static wd A(Activity activity) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        SpannableStringBuilder U2 = ul.U2(fg6.M0(2131746979, null));
        wd wdVar = alertDialog$Builder.a;
        wdVar.U = U2;
        int i = svb.L5;
        alertDialog$Builder.l(R.raw.permission_request_location, 72, svb.x0(null, i, false), null);
        alertDialog$Builder.m(i, null);
        alertDialog$Builder.j(fg6.M0(2131746975, null), new cf(activity, (byte) 0));
        alertDialog$Builder.g(fg6.M0(2131751730, null), null);
        return wdVar;
    }

    public static wd B(Activity activity, boolean z, TLRPC.User user, zj7 zj7Var, nvb nvbVar) {
        int[] iArr = new int[1];
        String[] strArr = {fg6.M0(2131745290, null), fg6.M0(2131745289, null), fg6.M0(2131745288, null), fg6.M0(2131745287, null)};
        LinearLayout l = gu2.l(activity, 1);
        l.setPadding(0, 0, 0, ul.M(4.0f));
        TextView textView = new TextView(activity);
        if (z) {
            textView.setText(fg6.M0(2131748588, null));
        } else if (user != null) {
            textView.setText(fg6.a0(null, null, 2131748585, ijc.k(user, true)));
        } else {
            textView.setText(fg6.M0(2131748586, null));
        }
        qwb.X(textView, svb.j5, nvbVar);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((fg6.a0 ? 5 : 3) | 48);
        l.addView(textView, n0f.t(-2, -2, (fg6.a0 ? 5 : 3) | 48, 24, z ? 4 : 0, 24, 8));
        int i = 0;
        while (i < 4) {
            l99 l99Var = new l99(activity, nvbVar);
            l99Var.d = (byte) 42;
            l99Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
            l99Var.setTag(Integer.valueOf(i));
            a(l99Var, svb.g7, svb.E5, nvbVar);
            l99Var.b(strArr[i], iArr[0] == i);
            l.addView(l99Var);
            l99Var.setOnClickListener(new bg(iArr, l));
            i++;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, activity);
        wd wdVar = alertDialog$Builder.a;
        if (z) {
            wdVar.S = fg6.M0(2131748587, null);
        } else {
            int i2 = svb.L5;
            int g = nvbVar != null ? nvbVar.g(i2) : svb.x0(null, i2, false);
            wdVar.c0 = new ula(activity, 0);
            wdVar.d0 = g;
            wdVar.e0 = -1;
            if (nvbVar == null) {
                alertDialog$Builder.m(i2, null);
            }
        }
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(fg6.M0(2131745132, null), new o(iArr, zj7Var, (byte) 7));
        alertDialog$Builder.h(fg6.M0(2131752563, null), null);
        return wdVar;
    }

    public static qy0 C(final long j, final long j2, final nvb nvbVar, final e eVar) {
        if (eVar.getParentActivity() == null) {
            return null;
        }
        qy0 i = er8.i(eVar.getParentActivity(), false, 1, nvbVar);
        i.O = fg6.M0(2131747599, null);
        i.P = true;
        CharSequence[] charSequenceArr = {fg6.a0("MuteFor", null, 2131748056, fg6.G(1, "Hours", new Object[0])), fg6.a0("MuteFor", null, 2131748056, fg6.G(8, "Hours", new Object[0])), fg6.a0("MuteFor", null, 2131748056, fg6.G(2, "Days", new Object[0])), fg6.M0(2131748057, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: hh
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3;
                if (i2 == 0) {
                    i3 = 0;
                } else {
                    int i4 = 1;
                    if (i2 != 1) {
                        i4 = 2;
                        if (i2 != 2) {
                            i4 = 3;
                        }
                    }
                    i3 = i4;
                }
                xv7.n(uic.t0).T(j, i3, j2);
                e eVar2 = eVar;
                if (h41.a(eVar2)) {
                    h41.z(eVar2, i3, 0, nvbVar).j();
                }
            }
        };
        i.L = charSequenceArr;
        i.K = onClickListener;
        return i;
    }

    public static void D(Context context, nvb nvbVar, vj vjVar) {
        int x0;
        int x02;
        int x03;
        int x04;
        int x05;
        if (context == null) {
            return;
        }
        int i = svb.j5;
        if (nvbVar != null) {
            x0 = nvbVar.g(i);
            x02 = nvbVar.g(svb.h5);
            nvbVar.g(svb.yj);
            nvbVar.g(svb.Cj);
            nvbVar.g(svb.E8);
            nvbVar.g(svb.G8);
            nvbVar.g(svb.i6);
            x03 = nvbVar.g(svb.Hi);
            x04 = nvbVar.g(svb.Di);
            x05 = nvbVar.g(svb.Fi);
        } else {
            x0 = svb.x0(null, i, false);
            x02 = svb.x0(null, svb.h5, false);
            svb.x0(null, svb.yj, false);
            svb.x0(null, svb.Cj, false);
            svb.x0(null, svb.E8, false);
            svb.x0(null, svb.G8, false);
            svb.x0(null, svb.i6, false);
            x03 = svb.x0(null, svb.Hi, false);
            x04 = svb.x0(null, svb.Di, false);
            x05 = svb.x0(null, svb.Fi, false);
        }
        int i2 = x04;
        int i3 = x05;
        in6 in6Var = new in6(context, nvbVar);
        ((qy0) in6Var.a).u0 = false;
        int[] iArr = {30, 60, yt7.E1, yt7.J2, 480, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
        kj kjVar = new kj(context, nvbVar, iArr);
        kjVar.setMinValue(0);
        kjVar.setMaxValue(20);
        kjVar.setTextColor(x0);
        kjVar.setValue(0);
        byte b = 1;
        kjVar.setFormatter(new dh(iArr, b));
        fj fjVar = new fj(context, kjVar, b);
        fjVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        fjVar.addView(frameLayout, n0f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131748054, null));
        textView.setTextColor(x0);
        gu2.s(textView, 1, 20.0f);
        frameLayout.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 13));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        fjVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        zb zbVar = new zb(context, (byte) 6);
        linearLayout.addView(kjVar, n0f.l(1.0f, 0, yt7.s4));
        kjVar.setOnValueChangedListener(new pg((byte) 18));
        zbVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        zbVar.setGravity(17);
        zbVar.setTextColor(x03);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(ul.o());
        int M = ul.M(8.0f);
        zbVar.setBackgroundDrawable(svb.i0(M, M, M, M, i2, i3, i3));
        zbVar.setText(fg6.M0(2131753851, null));
        fjVar.addView(zbVar, n0f.t(-1, 48, 83, 16, 15, 16, 16));
        zbVar.setOnClickListener(new qg((Object) iArr, (Object) kjVar, (Object) vjVar, (Object) in6Var, (byte) 2));
        qy0 qy0Var = (qy0) in6Var.a;
        qy0Var.N = fjVar;
        qy0Var.show();
        qy0Var.o0(x02);
        qy0Var.G(x02);
    }

    public static AlertDialog$Builder E(Context context, String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = str;
        HashMap hashMap = new HashMap();
        int i = svb.L5;
        hashMap.put("info1", Integer.valueOf(svb.x0(null, i, false)));
        hashMap.put("info2", Integer.valueOf(svb.x0(null, i, false)));
        alertDialog$Builder.l(R.raw.not_available, 52, svb.x0(null, i, false), hashMap);
        alertDialog$Builder.m(i, null);
        wdVar.X = true;
        alertDialog$Builder.j(fg6.M0(2131751999, null), null);
        wdVar.U = str2;
        return alertDialog$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static wd F(Activity activity, long j, final long j2, int i, final Runnable runnable, nvb nvbVar) {
        int i2;
        int i3;
        char c;
        CharSequence[] charSequenceArr;
        final long j3 = j;
        final int i4 = i;
        final SharedPreferences sharedPreferences = qh7.s1(uic.t0).Z3;
        final int[] iArr = new int[1];
        if (j3 != 0) {
            i3 = 0;
            int i5 = sharedPreferences.getInt("priority_" + j3, 3);
            iArr[0] = i5;
            if (i5 == 3) {
                iArr[0] = 0;
            } else if (i5 == 4) {
                iArr[0] = 1;
            } else if (i5 == 5) {
                iArr[0] = 2;
            } else if (i5 == 0) {
                iArr[0] = 3;
            } else {
                iArr[0] = 4;
            }
            charSequenceArr = new String[]{fg6.M0(2131747555, null), fg6.M0(2131747557, null), fg6.M0(2131747556, null), fg6.M0(2131747558, null), fg6.M0(2131747554, null)};
            i2 = 1;
        } else {
            i2 = 1;
            i3 = 0;
            if (i4 == 1) {
                iArr[0] = sharedPreferences.getInt("priority_messages", 1);
            } else if (i4 == 0) {
                iArr[0] = sharedPreferences.getInt("priority_group", 1);
            } else if (i4 == 2) {
                iArr[0] = sharedPreferences.getInt("priority_channel", 1);
            } else if (i4 == 3) {
                iArr[0] = sharedPreferences.getInt("priority_stories", 1);
            } else if (i4 == 4 || i4 == 5) {
                iArr[0] = sharedPreferences.getInt("priority_react", 1);
            }
            int i6 = iArr[0];
            if (i6 == 4) {
                iArr[0] = 0;
            } else if (i6 == 5) {
                iArr[0] = 1;
            } else {
                c = 2;
                if (i6 == 0) {
                    iArr[0] = 2;
                } else {
                    iArr[0] = 3;
                }
                CharSequence[] charSequenceArr2 = new String[4];
                charSequenceArr2[0] = fg6.M0(2131747557, null);
                charSequenceArr2[1] = fg6.M0(2131747556, null);
                charSequenceArr2[c] = fg6.M0(2131747558, null);
                charSequenceArr2[3] = fg6.M0(2131747554, null);
                charSequenceArr = charSequenceArr2;
            }
            c = 2;
            CharSequence[] charSequenceArr22 = new String[4];
            charSequenceArr22[0] = fg6.M0(2131747557, null);
            charSequenceArr22[1] = fg6.M0(2131747556, null);
            charSequenceArr22[c] = fg6.M0(2131747558, null);
            charSequenceArr22[3] = fg6.M0(2131747554, null);
            charSequenceArr = charSequenceArr22;
        }
        LinearLayout l = gu2.l(activity, i2);
        int i7 = i3;
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i7, nvbVar, activity);
        int i8 = i7;
        while (i8 < charSequenceArr.length) {
            l99 l99Var = new l99(activity, nvbVar);
            l99Var.setPadding(ul.M(4.0f), i7, ul.M(4.0f), i7);
            l99Var.setTag(Integer.valueOf(i8));
            a(l99Var, svb.g7, svb.E5, nvbVar);
            l99Var.b(charSequenceArr[i8], iArr[i7] == i8 ? 1 : i7);
            l.addView(l99Var);
            l99Var.setOnClickListener(new View.OnClickListener() { // from class: mg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    int i9 = 0;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = qh7.s1(uic.t0).Z3.edit();
                    long j4 = j3;
                    if (j4 != 0) {
                        int i10 = iArr2[0];
                        if (i10 == 0) {
                            i9 = 3;
                        } else if (i10 == 1) {
                            i9 = 4;
                        } else if (i10 == 2) {
                            i9 = 5;
                        } else if (i10 != 3) {
                            i9 = 1;
                        }
                        edit.putInt("priority_" + j4, i9);
                        xv7.n(uic.t0).f(j4, j2);
                    } else {
                        int i11 = iArr2[0];
                        int i12 = i11 == 0 ? 4 : i11 == 1 ? 5 : i11 == 2 ? 0 : 1;
                        int i13 = i4;
                        SharedPreferences sharedPreferences2 = sharedPreferences;
                        if (i13 == 1) {
                            edit.putInt("priority_messages", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_messages", 1);
                        } else if (i13 == 0) {
                            edit.putInt("priority_group", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_group", 1);
                        } else if (i13 == 2) {
                            edit.putInt("priority_channel", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_channel", 1);
                        } else if (i13 == 3) {
                            edit.putInt("priority_stories", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_stories", 1);
                        } else if (i13 == 4 || i13 == 5) {
                            edit.putInt("priority_react", i12);
                            iArr2[0] = sharedPreferences2.getInt("priority_react", 1);
                        }
                        xv7.n(uic.t0).g(i13);
                    }
                    edit.commit();
                    alertDialog$Builder.a.J0.run();
                    runnable.run();
                }
            });
            i8++;
            j3 = j;
            i4 = i;
            i7 = i7;
        }
        String M0 = fg6.M0(2131747581, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(fg6.M0(2131752563, null), null);
        return wdVar;
    }

    public static void G(int i, long j, b83 b83Var, Context context, TLRPC.Photo photo) {
        if (context != null) {
            bh bhVar = new bh(i, j, b83Var, context, photo);
            qy0 qy0Var = new qy0(1, (nvb) b83Var, context, true);
            qy0Var.F();
            qy0Var.O = fg6.M0(2131745885, null);
            qy0Var.P = true;
            CharSequence[] charSequenceArr = {fg6.M0(2131745894, null), fg6.M0(2131745900, null), fg6.M0(2131745893, null), fg6.M0(2131745902, null), fg6.M0(2131745899, null), fg6.M0(2131745897, null), fg6.M0(2131745896, null), fg6.M0(2131745898, null)};
            int[] iArr = {R.drawable.msg_clearcache, R.drawable.msg_report_fake, R.drawable.msg_report_violence, R.drawable.msg_block2, R.drawable.msg_report_drugs, R.drawable.msg_report_personal, R.drawable.msg_report_xxx, R.drawable.msg_report_other};
            ch chVar = new ch(new int[]{0, 6, 1, 2, 3, 4, 5, 100}, context, b83Var, bhVar, (byte) 0);
            qy0Var.L = charSequenceArr;
            qy0Var.M = iArr;
            qy0Var.K = chVar;
            qy0Var.show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r22v11 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r2v45, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [ie7] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public static in6 H(final Context context, final long j, long j2, int i, boolean z, final vj vjVar, Runnable runnable, uj ujVar, nvb nvbVar) {
        ?? r22;
        oi oiVar;
        Context context2;
        ViewGroup viewGroup;
        FrameLayout frameLayout;
        boolean[] zArr;
        ww7 ww7Var;
        long j3;
        int i2;
        t7 t7Var;
        boolean[] zArr2;
        int[] iArr;
        String[] strArr;
        TextView textView;
        Calendar calendar;
        boolean[] zArr3;
        int i3;
        int i4;
        oi oiVar2;
        String[] strArr2;
        int[] iArr2;
        t7 t7Var2;
        TextView textView2;
        TextView textView3;
        ?? r8;
        qy0 qy0Var;
        final t7 t7Var3;
        int i5;
        g99 g99Var;
        TLRPC.User X1;
        TLRPC.UserStatus userStatus;
        boolean z2;
        if (context == null) {
            return null;
        }
        final int[] iArr3 = {i};
        long e = uic.h(uic.t0).e();
        final in6 in6Var = new in6(context, nvbVar);
        ((qy0) in6Var.a).u0 = false;
        ww7 ww7Var2 = new ww7(context, nvbVar);
        int i6 = ujVar.a;
        int i7 = ujVar.c;
        int i8 = ujVar.b;
        ww7Var2.setTextColor(i6);
        ww7Var2.setTextOffset(ul.M(10.0f));
        ww7Var2.setItemCount(5);
        final ri riVar = new ri(context, nvbVar);
        riVar.setWrapSelectorWheel(true);
        riVar.setAllItemsCount(24);
        riVar.setItemCount(5);
        riVar.setTextColor(i6);
        riVar.setTextOffset(-ul.M(10.0f));
        final si siVar = new si(context, nvbVar);
        siVar.setWrapSelectorWheel(true);
        siVar.setAllItemsCount(60);
        siVar.setItemCount(5);
        siVar.setTextColor(i6);
        siVar.setTextOffset(-ul.M(34.0f));
        ?? frameLayout2 = new FrameLayout(context);
        oi oiVar3 = new oi(context, ww7Var2, riVar, siVar, (byte) 1);
        oiVar3.setClipToPadding(false);
        oiVar3.setClipChildren(false);
        oiVar3.setOrientation(1);
        frameLayout2.addView(oiVar3, n0f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
        ViewGroup frameLayout4 = new FrameLayout(context);
        oiVar3.addView(frameLayout4, n0f.t(-1, -2, 51, 22, 0, 0, 4));
        TextView textView4 = new TextView(context);
        if (j == e) {
            r22 = 0;
            textView4.setText(fg6.M0(2131745187, null));
        } else {
            r22 = 0;
            textView4.setText(fg6.M0(2131745532, null));
        }
        textView4.setTextColor(i6);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(ul.o());
        frameLayout4.addView(textView4, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView4.setOnTouchListener(new r8((byte) 12));
        boolean[] zArr4 = new boolean[1];
        zArr4[r22] = true;
        if (!ai3.D(j) || j == e || (X1 = qh7.s1(uic.t0).X1(Long.valueOf(j))) == null || X1.bot || (userStatus = X1.status) == null || userStatus.expires <= 0) {
            oiVar = oiVar3;
            context2 = context;
            viewGroup = frameLayout4;
            frameLayout = frameLayout3;
            zArr = zArr4;
            ww7Var = ww7Var2;
            j3 = e;
            i2 = -1;
            t7Var = null;
        } else {
            String k = ijc.k(X1, true);
            if (k.length() > 10) {
                z2 = r22;
                k = k.substring(z2 ? 1 : 0, 10).concat("…");
            } else {
                z2 = r22;
            }
            String str = k;
            frameLayout = frameLayout3;
            zArr = zArr4;
            oiVar = oiVar3;
            ww7Var = ww7Var2;
            j3 = e;
            i2 = -1;
            t7 t7Var4 = new t7(context, null, 0, ujVar.a, false, nvbVar);
            context2 = context;
            t7Var4.setLongClickEnabled(z2);
            t7Var4.setSubMenuOpenSide(2);
            t7Var4.setIcon(R.drawable.ic_ab_other);
            t7Var4.setBackground(svb.f0(i7, 1, -1));
            viewGroup = frameLayout4;
            viewGroup.addView(t7Var4, n0f.d(40, 40.0f, 53, 0.0f, 8.0f, 5.0f, 0.0f));
            t7Var4.g(1, fg6.a0(null, null, 2131745523, str));
            t7Var4.setContentDescription(fg6.M0(2131754834, null));
            t7Var = t7Var4;
        }
        byte b = 13;
        if (t7Var != null) {
            t7Var.setOnClickListener(new t(t7Var, ujVar, b));
            zArr2 = zArr;
            t7Var.setDelegate(new we((Object) vjVar, (Object) zArr2, (Object) in6Var, (byte) 0));
        } else {
            zArr2 = zArr;
        }
        g99 g99Var2 = new g99(context2);
        final d99 d99Var = new d99(R.raw.notify_toggle, ul.M(24.0f), ul.M(24.0f), true, null);
        d99Var.F(true);
        d99Var.h = true;
        d99Var.start();
        d99Var.I(40);
        d99Var.L(40);
        g99Var2.setScaleType(ImageView.ScaleType.CENTER);
        g99Var2.setAnimation(d99Var);
        g99Var2.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
        g99Var2.setBackground(svb.f0(i7, 1, i2));
        viewGroup.addView(g99Var2, n0f.d(40, 40.0f, 53, 0.0f, 8.0f, (t7Var != null ? 42 : 0) + 8, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context2);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        oi oiVar4 = oiVar;
        oiVar4.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        Calendar calendar2 = Calendar.getInstance();
        final zb zbVar = new zb(context2, (byte) 1);
        linearLayout.addView(ww7Var, n0f.l(0.5f, 0, yt7.s4));
        ww7Var.setMinValue(0);
        ww7Var.setMaxValue(365);
        ww7Var.setWrapSelectorWheel(false);
        ww7Var.setFormatter(new e((byte) 18));
        final ww7 ww7Var3 = ww7Var;
        final long j4 = j3;
        uw7 uw7Var = new uw7() { // from class: mf
            @Override // uw7
            public final void h(ww7 ww7Var4, int i9) {
                xj.g(zb.this, null, 0L, 0L, j4 == j ? 1 : 0, ww7Var3, riVar, siVar);
            }
        };
        ww7Var3.setOnValueChangedListener(uw7Var);
        riVar.setMinValue(0);
        riVar.setMaxValue(23);
        linearLayout.addView(riVar, n0f.l(0.2f, 0, yt7.s4));
        riVar.setFormatter(new e((byte) 20));
        riVar.setOnValueChangedListener(uw7Var);
        siVar.setMinValue(0);
        siVar.setMaxValue(59);
        siVar.setValue(0);
        siVar.setFormatter(new e((byte) 21));
        linearLayout.addView(siVar, n0f.l(0.3f, 0, yt7.s4));
        siVar.setOnValueChangedListener(uw7Var);
        if (j2 > 0 && j2 != 2147483646) {
            long j5 = 1000 * j2;
            calendar2.setTimeInMillis(System.currentTimeMillis());
            calendar2.set(12, 0);
            calendar2.set(13, 0);
            calendar2.set(14, 0);
            calendar2.set(11, 0);
            int timeInMillis = (int) ((j5 - calendar2.getTimeInMillis()) / 86400000);
            calendar2.setTimeInMillis(j5);
            if (timeInMillis >= 0) {
                siVar.setValue(calendar2.get(12));
                riVar.setValue(calendar2.get(11));
                ww7Var3 = ww7Var3;
                ww7Var3.setValue(timeInMillis);
            } else {
                ww7Var3 = ww7Var3;
            }
        }
        final boolean[] zArr5 = {true};
        g(zbVar, null, 0L, 0L, j4 == j ? 1 : 0, ww7Var3, riVar, siVar);
        if (ConnectionsManager.getInstance(uic.t0).isTestBackend()) {
            iArr = new int[]{0, 60, yt7.W4, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            strArr = new String[]{fg6.M0(2131748244, null), "Every minute", "Every 5 minutes", fg6.M0(2131748246, null), fg6.M0(2131748243, null), fg6.M0(2131748247, null), fg6.M0(2131748245, null), fg6.M0(2131748249, null), fg6.M0(2131748248, null), fg6.M0(2131748242, null)};
            textView = null;
        } else {
            iArr = new int[]{0, 86400, 604800, 1209600, 2592000, 7862400, 15724800, 31536000};
            textView = null;
            strArr = new String[]{fg6.M0(2131748244, null), fg6.M0(2131748246, null), fg6.M0(2131748243, null), fg6.M0(2131748247, null), fg6.M0(2131748245, null), fg6.M0(2131748249, null), fg6.M0(2131748248, null), fg6.M0(2131748242, null)};
        }
        if (z) {
            calendar = calendar2;
            zArr3 = zArr2;
            i3 = i8;
            i4 = 0;
            oiVar2 = oiVar4;
            strArr2 = strArr;
            iArr2 = iArr;
            t7Var2 = t7Var;
            textView2 = textView;
            textView3 = textView2;
            r8 = textView3;
        } else {
            ?? frameLayout5 = new FrameLayout(context2);
            int v = svb.v(i8, svb.r1(0.075f, i6));
            String[] strArr3 = strArr;
            int r1 = svb.r1(0.1f, i6);
            zArr3 = zArr2;
            textView3 = new TextView(context2);
            int[] iArr4 = iArr;
            calendar = calendar2;
            textView3.setTextSize(1, 13.0f);
            textView3.setTextColor(i6);
            i4 = 0;
            textView3.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
            int M = ul.M(14.0f);
            int v2 = svb.v(v, r1);
            textView3.setBackground(svb.i0(M, M, M, M, v, v2, v2));
            textView3.setGravity(17);
            i3 = i8;
            strArr2 = strArr3;
            ie7 ie7Var = new ie7(iArr4, iArr3, strArr2, textView3, (byte) 6);
            iArr2 = iArr4;
            ie7Var.run();
            frameLayout5.addView(textView3, n0f.d(-2, 28.0f, 1, 32.0f, 4.0f, 32.0f, 5.0f));
            ?? r2 = oiVar4;
            r2.addView(frameLayout5, n0f.o(-1, -2));
            t7Var2 = t7Var;
            r8 = ie7Var;
            textView2 = frameLayout5;
            oiVar2 = r2;
        }
        zbVar.setPadding(ul.M(34.0f), i4, ul.M(34.0f), i4);
        zbVar.setGravity(17);
        zbVar.setTextColor(ujVar.g);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(ul.o());
        int i9 = ujVar.h;
        float[] fArr = new float[1];
        fArr[i4] = 24.0f;
        zbVar.setBackground(jvb.e(i9, fArr));
        oiVar2.addView(zbVar, n0f.t(-1, 48, 83, 16, 15, 16, 16));
        int i10 = i3;
        final Calendar calendar3 = calendar;
        final boolean[] zArr6 = zArr3;
        zbVar.setOnClickListener(new View.OnClickListener() { // from class: hg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr5[0] = false;
                int i11 = j4 == j ? 1 : 0;
                ww7 ww7Var4 = ww7Var3;
                ri riVar2 = riVar;
                si siVar2 = siVar;
                boolean g = xj.g(null, null, 0L, 0L, i11, ww7Var4, riVar2, siVar2);
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar4 = calendar3;
                calendar4.setTimeInMillis(currentTimeMillis);
                calendar4.add(6, ww7Var4.getValue());
                calendar4.set(11, riVar2.getValue());
                calendar4.set(12, siVar2.getValue());
                if (g) {
                    calendar4.set(13, 0);
                    calendar4.set(14, 0);
                }
                vjVar.B((int) (calendar4.getTimeInMillis() / 1000), iArr3[0], zArr6[0]);
                ((qy0) in6Var.a).w0.run();
            }
        });
        qy0 qy0Var2 = (qy0) in6Var.a;
        qy0Var2.N = frameLayout2;
        qy0Var2.show();
        qy0Var2.setOnDismissListener(new kg(runnable, zArr5));
        qy0Var2.o0(i10);
        qy0Var2.G(i10);
        if (textView3 != null) {
            String[] strArr4 = strArr2;
            t7Var3 = t7Var2;
            i5 = 1;
            g99Var = g99Var2;
            qy0Var = qy0Var2;
            textView3.setOnClickListener(new mh(frameLayout, nvbVar, qy0Var, (FrameLayout) textView2, iArr2, strArr4, iArr3, (ie7) r8));
        } else {
            qy0Var = qy0Var2;
            t7Var3 = t7Var2;
            i5 = 1;
            g99Var = g99Var2;
        }
        final uk5[] uk5VarArr = new uk5[i5];
        final qy0 qy0Var3 = qy0Var;
        final boolean[] zArr7 = zArr3;
        g99Var.setOnClickListener(new View.OnClickListener() { // from class: ke
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String M0;
                boolean[] zArr8 = zArr7;
                byte b2 = 0;
                boolean z3 = zArr8[0];
                zArr8[0] = !z3;
                d99 d99Var2 = d99Var;
                int i11 = d99Var2.b0;
                if (z3) {
                    if (i11 < 40) {
                        d99Var2.I(40);
                    }
                    d99Var2.L(80);
                    d99Var2.start();
                } else {
                    if (i11 >= 40) {
                        d99Var2.I(0);
                    }
                    d99Var2.L(40);
                    d99Var2.start();
                }
                uk5[] uk5VarArr2 = uk5VarArr;
                uk5 uk5Var = uk5VarArr2[0];
                if (uk5Var != null) {
                    uk5Var.f(true);
                    uk5VarArr2[0] = null;
                }
                qh7 s1 = qh7.s1(uic.t0);
                long j6 = j;
                TLRPC.User X12 = s1.X1(Long.valueOf(j6));
                TLRPC.Chat M02 = qh7.s1(uic.t0).M0(Long.valueOf(-j6));
                uk5 uk5Var2 = new uk5(context, 3);
                uk5VarArr2[0] = uk5Var2;
                uk5Var2.s();
                uk5Var2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                uk5Var2.r(20.0f);
                uk5Var2.t(ul.M(12.0f), ul.M(4.0f), svb.r1(0.25f, -16777216));
                if (se2.V(M02)) {
                    M0 = fg6.M0(zArr8[0] ? 2131745527 : 2131745531, null);
                } else if (M02 != null || X12 == null) {
                    M0 = fg6.M0(zArr8[0] ? 2131745525 : 2131745529, null);
                } else if (j6 == j4) {
                    M0 = fg6.M0(zArr8[0] ? 2131745524 : 2131745528, null);
                } else {
                    M0 = fg6.a0(null, null, zArr8[0] ? 2131745526 : 2131745530, ijc.l(X12));
                }
                uk5Var2.u(M0);
                uk5Var2.d = 5000L;
                uk5Var2.o(1.0f, -((t7Var3 != null ? 42 : -8) + 20));
                uk5Var2.r0 = new ih(uk5Var2, b2);
                qy0 qy0Var4 = qy0Var3;
                qy0Var4.b.setClipToPadding(false);
                qy0Var4.b.setClipChildren(false);
                qy0Var4.b.addView(uk5Var2, n0f.d(-1, 200.0f, 48, 0.0f, -194.0f, 0.0f, 0.0f));
                uk5Var2.w();
            }
        });
        return in6Var;
    }

    public static in6 I(Context context, long j, vj vjVar, nvb nvbVar) {
        return H(context, j, -1L, 0, false, vjVar, null, new uj(nvbVar), nvbVar);
    }

    public static void J(Context context, long j, vj vjVar) {
        H(context, j, -1L, 0, false, vjVar, null, new uj(null), null);
    }

    public static AlertDialog$Builder K(Context context, String str, String str2) {
        return L(context, str, str2, null, null, null);
    }

    public static AlertDialog$Builder L(Context context, String str, String str2, String str3, Runnable runnable, nvb nvbVar) {
        if (context == null || str2 == null) {
            return null;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        if (str == null) {
            str = fg6.M0(R.string.AppName, null);
        }
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = str;
        wdVar.U = str2;
        if (str3 == null) {
            alertDialog$Builder.j(fg6.M0(2131747506, null), null);
            return alertDialog$Builder;
        }
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.j(str3, new he(runnable, (byte) 3));
        return alertDialog$Builder;
    }

    public static wd M(Context context, nvb nvbVar, String str, CharSequence charSequence, String str2, Runnable runnable) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = str;
        wdVar.U = charSequence;
        alertDialog$Builder.j(str2, new he(runnable, (byte) 4));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        return wdVar;
    }

    public static o8 N(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, View view, float f, float f2) {
        if (view == null) {
            return null;
        }
        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        o8Var.e = true;
        o8Var.c = (short) 220;
        o8Var.setOutsideTouchable(true);
        o8Var.setClippingEnabled(true);
        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
        o8Var.setFocusable(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
        o8Var.setInputMethodMode(2);
        o8Var.getContentView().setFocusableInTouchMode(true);
        float f3 = 0.0f;
        View view2 = view;
        float f4 = 0.0f;
        while (view2 != view.getRootView()) {
            f3 += view2.getX();
            f4 += view2.getY();
            view2 = (View) view2.getParent();
            if (view2 == null) {
                break;
            }
        }
        o8Var.showAtLocation(view.getRootView(), 0, (int) ((f3 + f) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth() / 2.0f)), (int) ((f4 + f2) - (actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight() / 2.0f)));
        o8Var.b();
        return o8Var;
    }

    public static void O(Context context, e eVar, String str, String str2, String str3, String str4, int i, String str5, nvb nvbVar, ek7 ek7Var) {
        nvb b1 = svb.b1(nvbVar);
        Activity X = ul.X(context);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        wd[] wdVarArr = new wd[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b1, context);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = str;
        wdVar.U = str2;
        wj wjVar = new wj(context);
        wjVar.setTextSize(1, 16.0f);
        int i2 = svb.j5;
        qwb.X(wjVar, i2, b1);
        qwb.D(wjVar, svb.Mi, b1);
        wjVar.setHint(str3);
        wjVar.setFocusable(true);
        wjVar.setInputType(147457);
        wjVar.setImeOptions(6);
        wjVar.setMaxLines(10);
        wjVar.setPadding(ul.M(16.0f), ul.M(11.0f), ul.M(16.0f), ul.M(11.0f));
        wjVar.setCursorWidth(1.5f);
        wjVar.B(svb.q6, b1);
        if (str4 != null) {
            wjVar.setText(str4);
        }
        wjVar.setOnEditorActionListener(new pf(wjVar, i, ek7Var, wdVarArr, currentFocus, (byte) 0));
        wjVar.addTextChangedListener(new ui(i, wjVar));
        ShapeDrawable b0 = svb.b0(ul.M(22.0f), svb.r1(0.06f, svb.w0(i2, b1)));
        mwb K = qwb.K(0.06f, i2);
        wjVar.setBackground(b0);
        qwb.j(wjVar, b0, K, null, b1);
        LinearLayout j = to9.j(context, 1);
        j.addView(wjVar, n0f.k(20.0f, 9.0f, 20.0f, 9.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(j);
        wdVar.a = Math.min(ul.M(320.0f), (ul.q.x * 85) / 100);
        byte b = 0;
        alertDialog$Builder.j(str5, new qf(wjVar, i, ek7Var, b));
        alertDialog$Builder.g(fg6.M0(2131752563, null), new e((byte) 19));
        wdVarArr[0] = wdVar;
        if (eVar != null) {
            ul.W2(X, eVar.getClassGuid());
        }
        wd wdVar2 = wdVarArr[0];
        wdVar2.k0 = false;
        wdVar2.setOnDismissListener(new rf(wjVar, eVar, X, b));
        wdVarArr[0].setOnShowListener(new sf(wjVar, b));
        wdVarArr[0].show();
        wjVar.setSelection(wjVar.getText().length());
    }

    public static void P(Context context, e eVar, nvb nvbVar, ek7 ek7Var) {
        O(context, eVar, fg6.M0(2131744398, null), fg6.M0(2131744405, null), fg6.M0(2131744379, null), null, 12, fg6.M0(2131751711, null), nvbVar, ek7Var);
    }

    public static in6 Q(Context context, long j, final vj vjVar, nvb nvbVar, int i) {
        int i2;
        int i3;
        int x0 = svb.x0(null, svb.j5, false);
        int x02 = svb.x0(null, svb.h5, false);
        svb.x0(null, svb.yj, false);
        svb.x0(null, svb.Cj, false);
        svb.x0(null, svb.E8, false);
        svb.x0(null, svb.G8, false);
        int i4 = svb.i6;
        svb.x0(null, i4, false);
        int x03 = svb.x0(null, svb.Hi, false);
        int x04 = svb.x0(null, svb.Di, false);
        svb.x0(null, svb.Fi, false);
        if (context == null) {
            return null;
        }
        final in6 in6Var = new in6(context, nvbVar);
        ((qy0) in6Var.a).u0 = false;
        final ww7 ww7Var = new ww7(context, nvbVar);
        ww7Var.setTextColor(x0);
        ww7Var.setTextOffset(ul.M(10.0f));
        ww7Var.setItemCount(5);
        final pj pjVar = new pj(context, nvbVar);
        pjVar.setWrapSelectorWheel(true);
        pjVar.setAllItemsCount(24);
        pjVar.setItemCount(5);
        pjVar.setTextColor(x0);
        pjVar.setTextOffset(-ul.M(10.0f));
        final qj qjVar = new qj(context, nvbVar);
        qjVar.setWrapSelectorWheel(true);
        qjVar.setAllItemsCount(60);
        qjVar.setItemCount(5);
        qjVar.setTextColor(x0);
        qjVar.setTextOffset(-ul.M(34.0f));
        oi oiVar = new oi(context, ww7Var, pjVar, qjVar, (byte) 7);
        oiVar.setOrientation(1);
        LinearLayout j2 = to9.j(context, 1);
        oiVar.addView(j2, n0f.t(-1, -2, 51, 22, 0, 22, 4));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(i == 1 ? 2131743969 : 2131746770, null));
        textView.setTextColor(x0);
        gu2.s(textView, 1, 20.0f);
        j2.addView(textView, n0f.t(-2, -2, 51, 0, 12, 0, 0));
        textView.setOnTouchListener(new r8((byte) 2));
        TextView textView2 = new TextView(context);
        qwb.X(textView2, svb.z6, nvbVar);
        gu2.q(14.0f, 1, 2131746769, textView2, null);
        j2.addView(textView2, n0f.t(-2, -2, 51, 0, 2, 0, 0));
        textView2.setOnTouchListener(new r8((byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setWeightSum(1.0f);
        oiVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        long currentTimeMillis = System.currentTimeMillis();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i5 = calendar.get(1);
        ou2 ou2Var = qh7.s1(uic.t0).n4.i;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long g = ou2Var.g(timeUnit) << 1;
        final long g2 = qh7.s1(uic.t0).n4.j.g(timeUnit) - 86400;
        final zb zbVar = new zb(context, (byte) 8);
        linearLayout.addView(ww7Var, n0f.l(0.5f, 0, yt7.s4));
        ww7Var.setMinValue(0);
        ww7Var.setMaxValue(365);
        ww7Var.setWrapSelectorWheel(false);
        ww7Var.setFormatter(new me(i5, (byte) 1));
        final int i6 = i == 1 ? 5 : 3;
        uw7 uw7Var = new uw7() { // from class: ig
            @Override // uw7
            public final void h(ww7 ww7Var2, int i7) {
                xj.g(zb.this, null, g, g2, i6, ww7Var, pjVar, qjVar);
            }
        };
        ww7Var.setOnValueChangedListener(uw7Var);
        pjVar.setMinValue(0);
        pjVar.setMaxValue(23);
        linearLayout.addView(pjVar, n0f.l(0.2f, 0, yt7.s4));
        pjVar.setFormatter(new e((byte) 23));
        pjVar.setOnValueChangedListener(uw7Var);
        qjVar.setMinValue(0);
        qjVar.setMaxValue(59);
        qjVar.setValue(0);
        qjVar.setFormatter(new e((byte) 24));
        linearLayout.addView(qjVar, n0f.l(0.3f, 0, yt7.s4));
        qjVar.setOnValueChangedListener(uw7Var);
        if (j <= 0 || j == 2147483646) {
            i2 = x02;
            i3 = i4;
        } else {
            long j3 = 1000 * j;
            i2 = x02;
            i3 = i4;
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            calendar.set(11, 0);
            int timeInMillis = (int) ((j3 - calendar.getTimeInMillis()) / 86400000);
            calendar.setTimeInMillis(j3);
            if (timeInMillis >= 0) {
                qjVar.setValue(calendar.get(12));
                pjVar.setValue(calendar.get(11));
                ww7Var.setValue(timeInMillis);
            }
        }
        final boolean[] zArr = {true};
        g(zbVar, null, g, g2, i6, ww7Var, pjVar, qjVar);
        zbVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        zbVar.setGravity(17);
        zbVar.setTextColor(x03);
        zbVar.setTextSize(1, 14.0f);
        zbVar.setTypeface(ul.o());
        zbVar.setBackground(jvb.e(x04, 8.0f));
        oiVar.addView(zbVar, n0f.t(-1, 48, 83, 16, 15, 16, 4));
        final int i7 = i6;
        zbVar.setOnClickListener(new View.OnClickListener() { // from class: jg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                zArr[0] = false;
                long j4 = g;
                long j5 = g2;
                byte b = i7;
                ww7 ww7Var2 = ww7Var;
                pj pjVar2 = pjVar;
                qj qjVar2 = qjVar;
                boolean g3 = xj.g(null, null, j4, j5, b, ww7Var2, pjVar2, qjVar2);
                long epochMilli = LocalDate.now().plusDays(ww7Var2.getValue()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                Calendar calendar2 = calendar;
                calendar2.setTimeInMillis(epochMilli);
                calendar2.set(11, pjVar2.getValue());
                calendar2.set(12, qjVar2.getValue());
                if (g3) {
                    calendar2.set(13, 0);
                }
                vjVar.B((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                ((qy0) in6Var.a).w0.run();
            }
        });
        b7f.b(zbVar, 0.02f, 1.2f);
        zb zbVar2 = new zb(context, (byte) 9);
        zbVar2.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        zbVar2.setGravity(17);
        zbVar2.setText(fg6.M0(i == 1 ? 2131748215 : 2131746767, null));
        zbVar2.setTextColor(x04);
        zbVar2.setTextSize(1, 14.0f);
        int M = ul.M(8.0f);
        int i8 = svb.d6;
        int x05 = svb.x0(null, i8, false);
        int x06 = svb.x0(null, i3, false);
        kg0 i0 = svb.i0(M, M, M, M, x05, x06, x06);
        mwb M2 = qwb.M(i8);
        mwb M3 = qwb.M(i3);
        zbVar2.setBackground(i0);
        qwb.j(zbVar2, i0, M2, M3, null);
        oiVar.addView(zbVar2, n0f.t(-1, 48, 83, 16, 0, 16, 16));
        zbVar2.setOnClickListener(new c0(zArr, vjVar, in6Var, (byte) 3));
        b7f.b(zbVar2, 0.02f, 1.2f);
        qy0 qy0Var = (qy0) in6Var.a;
        qy0Var.N = oiVar;
        qy0Var.show();
        qy0Var.setOnDismissListener(new h5(zArr));
        qy0Var.o0(i2);
        qy0Var.G(i2);
        return in6Var;
    }

    public static wd R(e eVar, nvb nvbVar) {
        if (eVar == null || eVar.getParentActivity() == null) {
            return null;
        }
        db6 db6Var = new db6(eVar.getParentActivity(), eVar.getResourceProvider());
        SpannableString spannableString = new SpannableString(Html.fromHtml(fg6.M0(2131753970, null).replace("\n", "<br>")));
        byte b = 0;
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new jj(uRLSpan.getURL(), eVar), spanStart, spanEnd, 0);
        }
        db6Var.setText(spannableString);
        db6Var.setTextSize(1, 16.0f);
        qwb.G(db6Var, svb.k5, nvbVar);
        qwb.C(db6Var, svb.l5, nvbVar);
        db6Var.setPadding(ul.M(23.0f), 0, ul.M(23.0f), 0);
        db6Var.setMovementMethod(new ql(b));
        qwb.X(db6Var, svb.j5, nvbVar);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, eVar.getParentActivity());
        alertDialog$Builder.n(db6Var);
        String M0 = fg6.M0(2131753971, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        alertDialog$Builder.j(fg6.M0(2131753969, null), new i6(eVar, (byte) 3));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        return wdVar;
    }

    public static AlertDialog$Builder S(Context context, TLRPC.EncryptedChat encryptedChat, nvb nvbVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        alertDialog$Builder.a.S = fg6.M0(2131748331, null);
        ww7 ww7Var = new ww7(context, null);
        ww7Var.setMinValue(0);
        ww7Var.setMaxValue(20);
        int i = encryptedChat.ttl;
        if (i > 0 && i < 16) {
            ww7Var.setValue(i);
        } else if (i == 30) {
            ww7Var.setValue(16);
        } else if (i == 60) {
            ww7Var.setValue(17);
        } else if (i == 3600) {
            ww7Var.setValue(18);
        } else if (i == 86400) {
            ww7Var.setValue(19);
        } else if (i == 604800) {
            ww7Var.setValue(20);
        } else if (i == 0) {
            ww7Var.setValue(0);
        }
        ww7Var.setFormatter(new pg((byte) 8));
        alertDialog$Builder.n(ww7Var);
        alertDialog$Builder.g(fg6.M0(2131751312, null), new o(encryptedChat, ww7Var, (byte) 9));
        return alertDialog$Builder;
    }

    public static void T(e eVar, int i, rvb rvbVar, qvb qvbVar) {
        int i2;
        byte b;
        String str;
        if (eVar.getParentActivity() == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        wj wjVar = new wj(parentActivity);
        String str2 = null;
        wjVar.setBackground(null);
        qwb.F(wjVar, svb.u5, svb.v5, svb.q7, null);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
        alertDialog$Builder.a.S = fg6.M0(2131748002, null);
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        byte b2 = 0;
        alertDialog$Builder.j(fg6.M0(2131751711, null), new dma(b2));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(parentActivity);
        if (i != 0) {
            textView.setText(ul.U2(fg6.M0(2131751072, null)));
        } else {
            textView.setText(fg6.M0(2131751073, null));
        }
        textView.setTextSize(1, 16.0f);
        textView.setPadding(ul.M(23.0f), ul.M(12.0f), ul.M(23.0f), ul.M(6.0f));
        int i3 = svb.j5;
        qwb.X(textView, i3, null);
        linearLayout.addView(textView, n0f.o(-1, -2));
        wjVar.setTextSize(1, 16.0f);
        qwb.X(wjVar, i3, null);
        wjVar.setMaxLines(1);
        wjVar.setLines(1);
        wjVar.setInputType(16385);
        wjVar.setGravity(51);
        wjVar.setSingleLine(true);
        wjVar.setImeOptions(6);
        wjVar.B(svb.G6, null);
        wjVar.setCursorSize(ul.M(20.0f));
        wjVar.setCursorWidth(1.5f);
        wjVar.setPadding(0, ul.M(4.0f), 0, 0);
        linearLayout.addView(wjVar, n0f.t(-1, 36, 51, 24, 6, 24, 0));
        wjVar.setOnEditorActionListener(new ai(b2));
        List asList = Arrays.asList("Ancient", "Antique", "Autumn", "Baby", "Barely", "Baroque", "Blazing", "Blushing", "Bohemian", "Bubbly", "Burning", "Buttered", "Classic", "Clear", "Cool", "Cosmic", "Cotton", "Cozy", "Crystal", "Dark", "Daring", "Darling", "Dawn", "Dazzling", "Deep", "Deepest", "Delicate", "Delightful", "Divine", "Double", "Downtown", "Dreamy", "Dusky", "Dusty", "Electric", "Enchanted", "Endless", "Evening", "Fantastic", "Flirty", "Forever", "Frigid", "Frosty", "Frozen", "Gentle", "Heavenly", "Hyper", "Icy", "Infinite", "Innocent", "Instant", "Luscious", "Lunar", "Lustrous", "Magic", "Majestic", "Mambo", "Midnight", "Millenium", "Morning", "Mystic", "Natural", "Neon", "Night", "Opaque", "Paradise", "Perfect", "Perky", "Polished", "Powerful", "Rich", "Royal", "Sheer", "Simply", "Sizzling", "Solar", "Sparkling", "Splendid", "Spicy", "Spring", "Stellar", "Sugared", "Summer", "Sunny", "Super", "Sweet", "Tender", "Tenacious", "Tidal", "Toasted", "Totally", "Tranquil", "Tropical", "True", "Twilight", "Twinkling", "Ultimate", "Ultra", "Velvety", "Vibrant", "Vintage", "Virtual", "Warm", "Warmest", "Whipped", "Wild", "Winsome");
        List asList2 = Arrays.asList("Ambrosia", "Attack", "Avalanche", "Blast", "Bliss", "Blossom", "Blush", "Burst", "Butter", "Candy", "Carnival", "Charm", "Chiffon", "Cloud", "Comet", "Delight", "Dream", "Dust", "Fantasy", "Flame", "Flash", "Fire", "Freeze", "Frost", "Glade", "Glaze", "Gleam", "Glimmer", "Glitter", "Glow", "Grande", "Haze", "Highlight", "Ice", "Illusion", "Intrigue", "Jewel", "Jubilee", "Kiss", "Lights", "Lollypop", "Love", "Luster", "Madness", "Matte", "Mirage", "Mist", "Moon", "Muse", "Myth", "Nectar", "Nova", "Parfait", "Passion", "Pop", "Rain", "Reflection", "Rhapsody", "Romance", "Satin", "Sensation", "Silk", "Shine", "Shadow", "Shimmer", "Sky", "Spice", "Star", "Sugar", "Sunrise", "Sunset", "Sun", "Twist", "Unbound", "Velvet", "Vibrant", "Waters", "Wine", "Wink", "Wonder", "Zone");
        HashMap hashMap = new HashMap();
        f10.r(9306112, hashMap, "Berry", 14598550, "Brandy");
        f10.r(8391495, hashMap, "Cherry", 16744272, "Coral");
        f10.r(14372985, hashMap, "Cranberry", 14423100, "Crimson");
        f10.r(14725375, hashMap, "Mauve", 16761035, "Pink");
        f10.r(16711680, hashMap, "Red", 16711807, "Rose");
        f10.r(8406555, hashMap, "Russet", 16720896, "Scarlet");
        f10.r(15856113, hashMap, "Seashell", 16724889, "Strawberry");
        f10.r(16760576, hashMap, "Amber", 15438707, "Apricot");
        f10.r(16508850, hashMap, "Banana", 10601738, "Citrus");
        f10.r(11560192, hashMap, "Ginger", 16766720, "Gold");
        f10.r(16640272, hashMap, "Lemon", 16753920, "Orange");
        f10.r(16770484, hashMap, "Peach", 16739155, "Persimmon");
        f10.r(14996514, hashMap, "Sunflower", 15893760, "Tangerine");
        f10.r(16763004, hashMap, "Topaz", 16776960, "Yellow");
        f10.r(3688720, hashMap, "Clover", 8628829, "Cucumber");
        f10.r(5294200, hashMap, "Emerald", 11907932, "Olive");
        f10.r(65280, hashMap, "Green", 43115, "Jade");
        f10.r(2730887, hashMap, "Jungle", 12582656, "Lime");
        f10.r(776785, hashMap, "Malachite", 10026904, "Mint");
        f10.r(11394989, hashMap, "Moss", 3234721, "Azure");
        f10.r(yt7.d4, hashMap, "Blue", 18347, "Cobalt");
        f10.r(5204422, hashMap, "Indigo", 96647, "Lagoon");
        f10.r(7461346, hashMap, "Aquamarine", 1182351, "Ultramarine");
        f10.r(128, hashMap, "Navy", 3101086, "Sapphire");
        f10.r(7788522, hashMap, "Sky", 32896, "Teal");
        f10.r(4251856, hashMap, "Turquoise", 10053324, "Amethyst");
        f10.r(5046581, hashMap, "Blackberry", 6373457, "Eggplant");
        f10.r(13148872, hashMap, "Lilac", 11894492, "Lavender");
        f10.r(13421823, hashMap, "Periwinkle", 8663417, "Plum");
        f10.r(6684825, hashMap, "Purple", 14204888, "Thistle");
        f10.r(14315734, hashMap, "Orchid", 2361920, "Violet");
        f10.r(4137225, hashMap, "Bronze", 3604994, "Chocolate");
        f10.r(8077056, hashMap, "Cinnamon", 3153694, "Cocoa");
        f10.r(7365973, hashMap, "Coffee", 7956873, "Rum");
        f10.r(5113350, hashMap, "Mahogany", 7875865, "Mocha");
        f10.r(12759680, hashMap, "Sand", 8924439, "Sienna");
        f10.r(7864585, hashMap, "Maple", 15787660, "Khaki");
        f10.r(12088115, hashMap, "Copper", 12144200, "Chestnut");
        f10.r(15653316, hashMap, "Almond", 16776656, "Cream");
        f10.r(12186367, hashMap, "Diamond", 11109127, "Honey");
        f10.r(16777200, hashMap, "Ivory", 15392968, "Pearl");
        f10.r(15725299, hashMap, "Porcelain", 13745832, "Vanilla");
        f10.r(16777215, hashMap, "White", 8421504, "Gray");
        f10.r(0, hashMap, "Black", 15266260, "Chrome");
        f10.r(3556687, hashMap, "Charcoal", 789277, "Ebony");
        f10.r(12632256, hashMap, "Silver", 16119285, "Smoke");
        f10.r(2499381, hashMap, "Steel", 5220413, "Apple");
        f10.r(8434628, hashMap, "Glacier", 16693933, "Melon");
        f10.r(12929932, hashMap, "Mulberry", 11126466, "Opal");
        hashMap.put(5547512, "Blue");
        qvb i4 = qvbVar == null ? svb.C0().i(false) : qvbVar;
        if (i4 == null || (i2 = i4.c) == 0) {
            i2 = ul.q(svb.r0())[0];
        }
        int red = Color.red(i2);
        int green = Color.green(i2);
        int blue = Color.blue(i2);
        Iterator it = hashMap.entrySet().iterator();
        int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        while (true) {
            b = 2;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Integer num = (Integer) entry.getKey();
            int red2 = Color.red(num.intValue());
            int i6 = (red + red2) / 2;
            int i7 = red - red2;
            int green2 = green - Color.green(num.intValue());
            int blue2 = blue - Color.blue(num.intValue());
            int i8 = ((green2 << 2) * green2) + ((((i6 + 512) * i7) * i7) >> 8) + ((((767 - i6) * blue2) * blue2) >> 8);
            if (i8 < i5) {
                str2 = (String) entry.getValue();
                i5 = i8;
            }
        }
        SecureRandom secureRandom = Utilities.b;
        if (secureRandom.nextInt() % 2 == 0) {
            str = ez6.o((String) asList.get(secureRandom.nextInt(asList.size())), " ", str2, new StringBuilder());
        } else {
            str = str2 + " " + ((String) asList2.get(secureRandom.nextInt(asList2.size())));
        }
        wjVar.setText(str);
        wjVar.setSelection(wjVar.length());
        sf sfVar = new sf(wjVar, b);
        wd wdVar = alertDialog$Builder.a;
        wdVar.setOnShowListener(sfVar);
        eVar.showDialog(wdVar);
        wjVar.requestFocus();
        wdVar.f(-1).setOnClickListener(new bi(eVar, wjVar, qvbVar, rvbVar, wdVar, (byte) 0));
    }

    public static void U(Activity activity, String str, int i, int i2, int i3, mkc mkcVar) {
        if (activity == null) {
            return;
        }
        final byte b = 0;
        int x0 = svb.x0(null, svb.j5, false);
        int x02 = svb.x0(null, svb.h5, false);
        svb.x0(null, svb.yj, false);
        svb.x0(null, svb.Cj, false);
        svb.x0(null, svb.E8, false);
        svb.x0(null, svb.G8, false);
        svb.x0(null, svb.i6, false);
        svb.x0(null, svb.Hi, false);
        svb.x0(null, svb.Di, false);
        svb.x0(null, svb.Fi, false);
        final byte b2 = 1;
        qy0 i4 = er8.i(activity, false, 1, null);
        i4.u0 = false;
        ni niVar = new ni(activity, null);
        oi oiVar = new oi(activity, niVar);
        oiVar.setOrientation(0);
        oiVar.setWeightSum(1.0f);
        niVar.setAllItemsCount(24);
        niVar.setItemCount(5);
        niVar.setTextColor(x0);
        niVar.setGravity(5);
        niVar.setTextOffset(-ul.M(12.0f));
        pi piVar = new pi(activity, null);
        piVar.setWrapSelectorWheel(true);
        piVar.setAllItemsCount(60);
        piVar.setItemCount(5);
        piVar.setTextColor(x0);
        piVar.setGravity(3);
        piVar.setTextOffset(ul.M(12.0f));
        final xg xgVar = new xg(i2, i3, niVar, piVar, i, oiVar);
        oiVar.addView(niVar, n0f.l(0.5f, 0, yt7.s4));
        niVar.setFormatter(new pg((byte) 9));
        niVar.setOnValueChangedListener(new uw7() { // from class: yg
            @Override // uw7
            public final void h(ww7 ww7Var, int i5) {
                byte b3 = b;
                xg xgVar2 = xgVar;
                switch (b3) {
                    case 0:
                        xgVar2.a(Boolean.TRUE);
                        break;
                    default:
                        xgVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        oiVar.addView(piVar, n0f.l(0.5f, 0, yt7.s4));
        piVar.setFormatter(new pg((byte) 10));
        piVar.setOnValueChangedListener(new uw7() { // from class: yg
            @Override // uw7
            public final void h(ww7 ww7Var, int i5) {
                byte b3 = b2;
                xg xgVar2 = xgVar;
                switch (b3) {
                    case 0:
                        xgVar2.a(Boolean.TRUE);
                        break;
                    default:
                        xgVar2.a(Boolean.TRUE);
                        break;
                }
            }
        });
        xgVar.a(Boolean.FALSE);
        qi qiVar = new qi(activity, niVar, piVar);
        qiVar.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextColor(x0);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        frameLayout.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        textView.setOnTouchListener(new r8((byte) 8));
        qiVar.addView(frameLayout, n0f.t(-1, -2, 51, 22, 0, 0, 4));
        qiVar.addView(oiVar, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
        g61 g61Var = new g61(null, activity, true);
        g61Var.setRoundRadius(24);
        g61Var.i(fg6.M0(2131745345, null), false, true);
        g61Var.setOnClickListener(new g5(r1, b2));
        qiVar.addView(g61Var, n0f.t(-1, 48, 0, 16, 12, 16, 12));
        i4.N = qiVar;
        i4.show();
        i4.setOnDismissListener(new rf(mkcVar, niVar, piVar, b2));
        i4.o0(x02);
        i4.G(x02);
        qy0[] qy0VarArr = {i4};
    }

    public static wd V(Activity activity, final long j, final long j2, String str, final Runnable runnable, nvb nvbVar) {
        String[] strArr;
        final String str2 = str;
        SharedPreferences sharedPreferences = qh7.s1(uic.t0).Z3;
        boolean z = true;
        final int[] iArr = new int[1];
        if (j != 0) {
            int i = sharedPreferences.getInt(str2, 0);
            iArr[0] = i;
            if (i == 3) {
                iArr[0] = 2;
            } else if (i == 2) {
                iArr[0] = 3;
            }
            strArr = new String[]{fg6.M0(2131743210, null), fg6.M0(2131745039, null), fg6.M0(2131748467, null), fg6.M0(2131743209, null)};
        } else {
            int i2 = sharedPreferences.getInt(str2, 0);
            iArr[0] = i2;
            if (i2 == 0) {
                iArr[0] = 1;
            } else if (i2 == 1) {
                iArr[0] = 2;
            } else if (i2 == 2) {
                iArr[0] = 0;
            }
            strArr = new String[]{fg6.M0(2131743209, null), fg6.M0(2131743210, null), fg6.M0(2131745039, null), fg6.M0(2131748467, null), fg6.M0(2131747496, null)};
        }
        String[] strArr2 = strArr;
        LinearLayout l = gu2.l(activity, 1);
        final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, activity);
        int i3 = 0;
        while (i3 < strArr2.length) {
            l99 l99Var = new l99(activity, nvbVar);
            l99Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
            l99Var.setTag(Integer.valueOf(i3));
            a(l99Var, svb.g7, svb.E5, nvbVar);
            l99Var.b(strArr2[i3], iArr[0] == i3 ? z : false);
            l.addView(l99Var);
            l99Var.setOnClickListener(new View.OnClickListener() { // from class: dg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    int[] iArr2 = iArr;
                    iArr2[0] = intValue;
                    SharedPreferences.Editor edit = qh7.s1(uic.t0).Z3.edit();
                    long j3 = j;
                    String str3 = str2;
                    if (j3 != 0) {
                        int i4 = iArr2[0];
                        if (i4 == 0) {
                            edit.putInt(str3, 0);
                        } else if (i4 == 1) {
                            edit.putInt(str3, 1);
                        } else if (i4 == 2) {
                            edit.putInt(str3, 3);
                        } else if (i4 == 3) {
                            edit.putInt(str3, 2);
                        }
                        xv7.n(uic.t0).f(j3, j2);
                    } else {
                        int i5 = iArr2[0];
                        if (i5 == 0) {
                            edit.putInt(str3, 2);
                        } else if (i5 == 1) {
                            edit.putInt(str3, 0);
                        } else if (i5 == 2) {
                            edit.putInt(str3, 1);
                        } else if (i5 == 3) {
                            edit.putInt(str3, 3);
                        } else if (i5 == 4) {
                            edit.putInt(str3, 4);
                        }
                        if (str3.equals("vibrate_channel")) {
                            xv7.n(uic.t0).g(2);
                        } else if (str3.equals("vibrate_group")) {
                            xv7.n(uic.t0).g(0);
                        } else {
                            boolean equals = str3.equals("vibrate_react");
                            int i6 = uic.t0;
                            if (equals) {
                                xv7.n(i6).g(4);
                            } else {
                                xv7.n(i6).g(1);
                            }
                        }
                    }
                    edit.commit();
                    alertDialog$Builder.a.J0.run();
                    runnable.run();
                }
            });
            i3++;
            str2 = str;
            z = true;
        }
        String M0 = fg6.M0(2131743211, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        alertDialog$Builder.n(l);
        alertDialog$Builder.j(fg6.M0(2131752563, null), null);
        return wdVar;
    }

    public static wd W(Context context, nvb nvbVar, String[] strArr, int i, String str, String str2, pv2 pv2Var) {
        nvb nvbVar2;
        boolean z;
        byte b = 1;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            for (String str3 : strArr) {
                if (activity.checkSelfPermission(str3) != 0 && activity.shouldShowRequestPermissionRationale(str3)) {
                    nvbVar2 = nvbVar;
                    z = true;
                    break;
                }
            }
        }
        nvbVar2 = nvbVar;
        z = false;
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar2, context);
        int i2 = svb.L5;
        alertDialog$Builder.l(i, 72, svb.x0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        if (z) {
            str = str2;
        }
        SpannableStringBuilder U2 = ul.U2(str);
        wd wdVar = alertDialog$Builder.a;
        wdVar.U = U2;
        alertDialog$Builder.j(fg6.M0(z ? 2131746975 : 2131752883, null), new og(z, (Object) context, (Object) atomicBoolean, (Object) pv2Var, (byte) 0));
        alertDialog$Builder.g(fg6.M0(2131752878, null), new o(atomicBoolean, pv2Var, (byte) 6));
        wdVar.setOnDismissListener(new vf(atomicBoolean, pv2Var, b));
        return wdVar;
    }

    public static void X(int i, long j, int i2, mkc mkcVar) {
        Y(i, j, i2, mkcVar, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Y(final int i, final long j, int i2, mkc mkcVar, long j2) {
        nvb b83Var;
        nvb nvbVar;
        TLRPC.Chat chat;
        char c;
        Activity activity;
        long M1 = qh7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = ai3.j(qh7.s1(i).P2(j));
        }
        long j3 = i2 * M1;
        x4b.v(i, false).P.put(Long.valueOf(j), Integer.valueOf(i2));
        if (j3 <= 0 || j2 == j3) {
            mkcVar.a(Long.valueOf(j3));
            return false;
        }
        final long j4 = M1;
        final qe qeVar = new qe(i, j3, j, mkcVar, j4, (byte) 1);
        if (j4 <= qh7.s1(i).a4.getLong(er8.n(j, "ask_paid_message_", "_price"), 0L)) {
            qeVar.run();
            return true;
        }
        Activity v0 = ul.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.r0().V0()) {
            if (S == null) {
                nvbVar = null;
                String r = ai3.r(i, j);
                if (se2.o0(i, j)) {
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i3 = (int) j4;
                Object[] objArr = new Object[1];
                objArr[c] = r;
                spannableStringBuilder.append((CharSequence) ul.U2(fg6.K("MessageLockedStarsConfirmMessage1", i3, ',', objArr)));
                spannableStringBuilder.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, fg6.M0(2131748298, null), spannableStringBuilder, fg6.M0(2131748311, null), fg6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new mkc() { // from class: af
                    @Override // mkc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = qh7.s1(i4).a4.edit();
                            long j5 = j;
                            edit.putLong(er8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            x4b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        ul.e3(qeVar);
                    }
                }, nvbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                b83Var = S.getResourceProvider();
                nvbVar = b83Var;
                String r2 = ai3.r(i, j);
                if (se2.o0(i, j)) {
                    r2 = vr4.i(i, j);
                } else if (S instanceof gw1) {
                    gw1 gw1Var = (gw1) S;
                    if (gw1Var.v4 && gw1Var.a() == j && (chat = gw1Var.u4) != null) {
                        c = 0;
                        activity = v0;
                        r2 = ai3.r(i, -chat.id);
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        int i32 = (int) j4;
                        Object[] objArr2 = new Object[1];
                        objArr2[c] = r2;
                        spannableStringBuilder2.append((CharSequence) ul.U2(fg6.K("MessageLockedStarsConfirmMessage1", i32, ',', objArr2)));
                        spannableStringBuilder2.append((CharSequence) " ");
                        if (i2 != 1) {
                            spannableStringBuilder2.append((CharSequence) ul.U2(fg6.H(',', "MessageLockedStarsConfirmMessage2One", i32)));
                        } else {
                            spannableStringBuilder2.append((CharSequence) ul.U2(fg6.H(',', "MessageLockedStarsConfirmMessage2Many1", (int) j3)));
                            spannableStringBuilder2.append((CharSequence) " ");
                            spannableStringBuilder2.append((CharSequence) ul.U2(fg6.H(',', "MessageLockedStarsConfirmMessage2Many2", i2)));
                        }
                        f0(activity, fg6.M0(2131748298, null), spannableStringBuilder2, fg6.M0(2131748311, null), fg6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new mkc() { // from class: af
                            @Override // mkc
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    int i4 = i;
                                    SharedPreferences.Editor edit = qh7.s1(i4).a4.edit();
                                    long j5 = j;
                                    edit.putLong(er8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                                    x4b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                                }
                                ul.e3(qeVar);
                            }
                        }, nvbVar, true);
                        return true;
                    }
                }
                c = 0;
                activity = v0;
                SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
                int i322 = (int) j4;
                Object[] objArr22 = new Object[1];
                objArr22[c] = r2;
                spannableStringBuilder22.append((CharSequence) ul.U2(fg6.K("MessageLockedStarsConfirmMessage1", i322, ',', objArr22)));
                spannableStringBuilder22.append((CharSequence) " ");
                if (i2 != 1) {
                }
                f0(activity, fg6.M0(2131748298, null), spannableStringBuilder22, fg6.M0(2131748311, null), fg6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new mkc() { // from class: af
                    @Override // mkc
                    public final void a(Object obj) {
                        if (((Boolean) obj).booleanValue()) {
                            int i4 = i;
                            SharedPreferences.Editor edit = qh7.s1(i4).a4.edit();
                            long j5 = j;
                            edit.putLong(er8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                            x4b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                        }
                        ul.e3(qeVar);
                    }
                }, nvbVar, true);
                return true;
            }
        }
        b83Var = new b83();
        nvbVar = b83Var;
        String r22 = ai3.r(i, j);
        if (se2.o0(i, j)) {
        }
        c = 0;
        activity = v0;
        SpannableStringBuilder spannableStringBuilder222 = new SpannableStringBuilder();
        int i3222 = (int) j4;
        Object[] objArr222 = new Object[1];
        objArr222[c] = r22;
        spannableStringBuilder222.append((CharSequence) ul.U2(fg6.K("MessageLockedStarsConfirmMessage1", i3222, ',', objArr222)));
        spannableStringBuilder222.append((CharSequence) " ");
        if (i2 != 1) {
        }
        f0(activity, fg6.M0(2131748298, null), spannableStringBuilder222, fg6.M0(2131748311, null), fg6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new mkc() { // from class: af
            @Override // mkc
            public final void a(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    int i4 = i;
                    SharedPreferences.Editor edit = qh7.s1(i4).a4.edit();
                    long j5 = j;
                    edit.putLong(er8.n(j5, "ask_paid_message_", "_price"), j4).apply();
                    x4b.v(i4, false).O.put(Long.valueOf(j5), Long.valueOf(System.currentTimeMillis()));
                }
                ul.e3(qeVar);
            }
        }, nvbVar, true);
        return true;
    }

    public static boolean Z(int i, ArrayList arrayList, int i2, mkc mkcVar) {
        nvb b83Var;
        nvb nvbVar;
        if (arrayList.isEmpty()) {
            mkcVar.a(new HashMap());
            return false;
        }
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        long j2 = 0;
        boolean z = true;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            Long l = (Long) obj;
            int i5 = i3;
            long longValue = l.longValue();
            long M1 = qh7.s1(i).M1(longValue);
            if (M1 <= j && longValue > j) {
                M1 = ai3.j(qh7.s1(i).P2(longValue));
            }
            hashMap.put(l, Long.valueOf(M1));
            j2 += M1;
            long j3 = j;
            x4b.v(i, false).P.put(l, Integer.valueOf(i2));
            if (M1 > j3) {
                i5++;
            }
            if (M1 > j3 && z && qh7.s1(i).a4.getLong(er8.n(longValue, "ask_paid_message_", "_price"), j3) < M1) {
                z = false;
            }
            i3 = i5;
            j = 0;
        }
        int i6 = i3;
        long max = j2 * Math.max(1, i2);
        if (z || max <= 0) {
            mkcVar.a(hashMap);
            return false;
        }
        Activity v0 = ul.v0();
        e S = LaunchActivity.S();
        if (!PhotoViewer.r0().V0()) {
            if (S == null) {
                nvbVar = null;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) ul.U2(fg6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) ul.U2(fg6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', fg6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, fg6.M0(2131748298, null), spannableStringBuilder, fg6.M0(2131748311, null), fg6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ze(i, max, nvbVar, mkcVar, v0, arrayList, hashMap), nvbVar, true);
                return true;
            }
            if (!S.hasShownSheet()) {
                b83Var = S.getResourceProvider();
                nvbVar = b83Var;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) ul.U2(fg6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
                spannableStringBuilder2.append((CharSequence) " ");
                spannableStringBuilder2.append((CharSequence) ul.U2(fg6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', fg6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
                f0(v0, fg6.M0(2131748298, null), spannableStringBuilder2, fg6.M0(2131748311, null), fg6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ze(i, max, nvbVar, mkcVar, v0, arrayList, hashMap), nvbVar, true);
                return true;
            }
        }
        b83Var = new b83();
        nvbVar = b83Var;
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        spannableStringBuilder22.append((CharSequence) ul.U2(fg6.H(',', "MessageLockedStarsConfirmMessageMulti1", i6)));
        spannableStringBuilder22.append((CharSequence) " ");
        spannableStringBuilder22.append((CharSequence) ul.U2(fg6.K("MessageLockedStarsConfirmMessageMulti2", (int) max, ',', fg6.H(',', "MessageLockedStarsConfirmMessageMulti2Messages", Math.max(1, i6) * i2))));
        f0(v0, fg6.M0(2131748298, null), spannableStringBuilder22, fg6.M0(2131748311, null), fg6.H(',', "MessageLockedStarsConfirmMessagePay", i2), new ze(i, max, nvbVar, mkcVar, v0, arrayList, hashMap), nvbVar, true);
        return true;
    }

    public static void a(l99 l99Var, int i, int i2, nvb nvbVar) {
        for (int i3 = 0; i3 < l99Var.getChildCount(); i3++) {
            View childAt = l99Var.getChildAt(i3);
            if (childAt instanceof RadioButton) {
                qwb.O((RadioButton) childAt, i, i2, nvbVar);
                return;
            }
        }
        l99Var.a(svb.w0(i, nvbVar), svb.w0(i2, nvbVar));
    }

    public static boolean a0(int i, long j) {
        long M1 = qh7.s1(i).M1(j);
        if (M1 <= 0 && j > 0) {
            M1 = ai3.j(qh7.s1(i).P2(j));
        }
        return M1 > 0 && M1 > qh7.s1(i).a4.getLong(er8.n(j, "ask_paid_message_", "_price"), 0L);
    }

    public static void b(ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(1375315200000L);
        int i = 1;
        int i2 = calendar.get(1);
        int i3 = calendar.get(2);
        int i4 = calendar.get(5);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i5 = calendar.get(1);
        int i6 = calendar.get(2);
        int i7 = calendar.get(5);
        ww7Var3.setMaxValue(i5);
        ww7Var3.setMinValue(i2);
        int value = ww7Var3.getValue();
        ww7Var2.setMaxValue(value == i5 ? i6 : 11);
        ww7Var2.setMinValue(value == i2 ? i3 : 0);
        int value2 = ww7Var2.getValue();
        calendar.set(1, value);
        calendar.set(2, value2);
        int actualMaximum = calendar.getActualMaximum(5);
        if (value == i5 && value2 == i6) {
            actualMaximum = Math.min(i7, actualMaximum);
        }
        ww7Var.setMaxValue(actualMaximum);
        if (value == i2 && value2 == i3) {
            i = i4;
        }
        ww7Var.setMinValue(i);
    }

    public static void b0(wj wjVar, wd wdVar, e eVar) {
        if (eVar.getParentActivity() != null) {
            ul.v1(wjVar);
            String obj = wjVar.getText().toString();
            int i = svb.a;
            rvb rvbVar = new rvb();
            rvbVar.b = new File(a.h(), "theme" + Utilities.b.nextLong() + ".attheme").getAbsolutePath();
            rvbVar.a = obj;
            svb.g0 = svb.a1(svb.I.j0);
            rvbVar.F = uic.t0;
            svb.x1(rvbVar, true, true, false);
            yt7.e().k(yt7.t4, new Object[0]);
            new ThemeEditorView().d(eVar.getParentActivity(), rvbVar);
            wdVar.dismiss();
            SharedPreferences e1 = qh7.e1();
            if (e1.getBoolean("themehint", false)) {
                return;
            }
            e1.edit().putBoolean("themehint", true).commit();
            try {
                Toast.makeText(eVar.getParentActivity(), fg6.M0(2131751668, null), 1).show();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public static long c(g61 g61Var, ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3, ww7 ww7Var4) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(currentTimeMillis);
        int i = 1;
        int i2 = calendar.get(1);
        int value = ((ww7Var2.getValue() - 120) / 12) + i2;
        calendar.clear();
        calendar.set(1, value);
        calendar.set(2, (ww7Var2.getValue() - 120) % 12);
        ww7Var.setMinValue(1);
        ww7Var.setMaxValue(calendar.getActualMaximum(5));
        int value2 = ww7Var.getValue();
        int value3 = ww7Var3.getValue();
        int value4 = ww7Var4.getValue();
        calendar.set(5, value2);
        calendar.set(11, value3);
        calendar.set(12, value4);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        if (g61Var != null) {
            if (value2 == 0) {
                i = 0;
            } else if (i2 != value) {
                i = 2;
            }
            g61Var.setText(fg6.D0().w0(i + 9).format(timeInMillis));
        }
        return timeInMillis;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wd c0(final int i, TLRPC.TL_error tL_error, e eVar, TLObject tLObject, Object... objArr) {
        String str;
        char c;
        String str2;
        final long j;
        long m;
        if (tL_error != null && tL_error.code != 406 && (str = tL_error.text) != null) {
            if ("BALANCE_TOO_LOW".equalsIgnoreCase(str)) {
                final long l = x4b.l(tLObject);
                if (tLObject instanceof TLRPC.TL_messages_sendMessage) {
                    m = ai3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                    m = ai3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) {
                    m = ai3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer);
                } else if (tLObject instanceof TLRPC.TL_messages_forwardMessages) {
                    m = ai3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer);
                } else if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                    m = ai3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer);
                } else {
                    j = 0;
                    if (l > 0) {
                        x4b.v(i, false).n(new Runnable() { // from class: gh
                            @Override // java.lang.Runnable
                            public final void run() {
                                nvb b83Var;
                                Activity v0 = ul.v0();
                                e S = LaunchActivity.S();
                                if (!PhotoViewer.r0().V0()) {
                                    if (S == null) {
                                        b83Var = null;
                                    } else if (!S.hasShownSheet()) {
                                        b83Var = S.getResourceProvider();
                                    }
                                    nvb nvbVar = b83Var;
                                    int i2 = i;
                                    long j2 = j;
                                    new q6b(v0, nvbVar, l, 13, ai3.r(i2, j2), new uc((byte) 10), j2).show();
                                }
                                b83Var = new b83();
                                nvb nvbVar2 = b83Var;
                                int i22 = i;
                                long j22 = j;
                                new q6b(v0, nvbVar2, l, 13, ai3.r(i22, j22), new uc((byte) 10), j22).show();
                            }
                        }, true, true);
                        return null;
                    }
                }
                j = m;
                if (l > 0) {
                }
            } else {
                if (tL_error.text.equals("JOIN_GUARD_TIMEOUT")) {
                    r0(eVar, fg6.M0(2131749113, null), fg6.M0(2131749114, null), null);
                    return null;
                }
                boolean z = tLObject instanceof TLRPC.TL_messages_sendMessage;
                if (z && tL_error.text.contains("PRIVACY_PREMIUM_REQUIRED")) {
                    long m2 = ai3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer);
                    if (m2 >= 0) {
                        str2 = ijc.k(qh7.s1(i).X1(Long.valueOf(m2)), true);
                    } else {
                        TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-m2));
                        str2 = M0 != null ? M0.title : "";
                    }
                    r0(eVar == null ? LaunchActivity.Q() : eVar, fg6.M0(2131748283, null), fg6.a0(null, null, 2131748284, str2), null);
                    qh7.s1(i).k2(0, m2);
                    return null;
                }
                boolean z2 = tLObject instanceof TLRPC.TL_messages_initHistoryImport;
                if (z2 || (tLObject instanceof TLRPC.TL_messages_checkHistoryImportPeer) || (tLObject instanceof TLRPC.TL_messages_checkHistoryImport) || (tLObject instanceof TLRPC.TL_messages_startHistoryImport)) {
                    TLRPC.InputPeer inputPeer = z2 ? ((TLRPC.TL_messages_initHistoryImport) tLObject).peer : tLObject instanceof TLRPC.TL_messages_startHistoryImport ? ((TLRPC.TL_messages_startHistoryImport) tLObject).peer : null;
                    e Q = eVar == null ? LaunchActivity.Q() : eVar;
                    if (tL_error.text.contains("USER_IS_BLOCKED")) {
                        r0(Q, fg6.M0(2131749000, null), fg6.M0(2131748999, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("USER_NOT_MUTUAL_CONTACT")) {
                        r0(Q, fg6.M0(2131749000, null), fg6.M0(2131748991, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_PEER_TYPE_INVALID")) {
                        if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                            r0(Q, fg6.M0(2131749000, null), fg6.M0(2131749005, null), null);
                            return null;
                        }
                        r0(Q, fg6.M0(2131749000, null), fg6.M0(2131749006, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("CHAT_ADMIN_REQUIRED")) {
                        r0(Q, fg6.M0(2131749000, null), fg6.M0(2131749002, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("IMPORT_FORMAT")) {
                        r0(Q, fg6.M0(2131749000, null), fg6.M0(2131749004, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("PEER_ID_INVALID")) {
                        r0(Q, fg6.M0(2131749000, null), fg6.M0(2131749001, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_LANG_NOT_FOUND")) {
                        r0(Q, fg6.M0(2131749000, null), fg6.M0(2131749003, null), null);
                        return null;
                    }
                    if (tL_error.text.contains("IMPORT_UPLOAD_FAILED")) {
                        r0(Q, fg6.M0(2131749000, null), fg6.M0(2131748998, null), null);
                        return null;
                    }
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        j0(tL_error.text, Q);
                        return null;
                    }
                    r0(Q, fg6.M0(2131749000, null), fg6.M0(2131751063, null) + "\n" + tL_error.text, null);
                } else {
                    if ((tLObject instanceof TL_account.saveSecureValue) || (tLObject instanceof TL_account.getAuthorizationForm)) {
                        e Q2 = eVar == null ? LaunchActivity.Q() : eVar;
                        if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                            r0(Q2, null, fg6.M0(2131748926, null), null);
                            return null;
                        }
                        if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            r0(Q2, null, fg6.M0(2131750640, null), null);
                            return null;
                        }
                        if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                            u0(Q2.getParentActivity(), fg6.M0(2131743417, null), true);
                            return null;
                        }
                        r0(Q2, null, fg6.M0(2131751063, null) + "\n" + tL_error.text, null);
                        return null;
                    }
                    boolean z3 = tLObject instanceof TLRPC.TL_channels_joinChannel;
                    int i2 = yt7.O0;
                    if (z3 || (tLObject instanceof TLRPC.TL_channels_editAdmin) || (tLObject instanceof TLRPC.TL_channels_inviteToChannel) || (tLObject instanceof TLRPC.TL_messages_addChatUser) || (tLObject instanceof TLRPC.TL_messages_startBot) || (tLObject instanceof TLRPC.TL_channels_editBanned) || (tLObject instanceof TLRPC.TL_messages_editChatDefaultBannedRights) || (tLObject instanceof TLRPC.TL_messages_editChatAdmin) || (tLObject instanceof TLRPC.TL_messages_migrateChat) || (tLObject instanceof TL_phone.inviteToGroupCall)) {
                        String str3 = tL_error.text;
                        if (eVar != null) {
                            if (!str3.equals("CHANNELS_TOO_MUCH")) {
                                e0(tL_error, eVar, objArr.length > 0 ? ((Boolean) objArr[0]).booleanValue() : false, objArr.length > 1 ? ((Boolean) objArr[1]).booleanValue() : false, tLObject);
                                return null;
                            }
                            if (eVar.getParentActivity() != null) {
                                eVar.showDialog(new z86(5, i, null, eVar.getParentActivity(), eVar));
                                return null;
                            }
                            if (z3 || (tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                eVar.presentFragment(new v4c(0));
                                return null;
                            }
                            eVar.presentFragment(new v4c(1));
                            return null;
                        }
                        if (str3.equals("PEER_FLOOD")) {
                            yt7.f(i).k(i2, 1);
                            return null;
                        }
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_createChat) {
                            e Q3 = eVar == null ? LaunchActivity.Q() : eVar;
                            if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (Q3.getParentActivity() != null) {
                                    Q3.showDialog(new z86(5, i, null, Q3.getParentActivity(), Q3));
                                    return null;
                                }
                                Q3.presentFragment(new v4c(2));
                                return null;
                            }
                            e eVar2 = Q3;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                j0(tL_error.text, eVar2);
                                return null;
                            }
                            e0(tL_error, eVar2, false, false, tLObject);
                            return null;
                        }
                        if (tLObject instanceof TLRPC.TL_channels_createChannel) {
                            e Q4 = eVar == null ? LaunchActivity.Q() : eVar;
                            if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (Q4.getParentActivity() != null) {
                                    Q4.showDialog(new z86(5, i, null, Q4.getParentActivity(), Q4));
                                    return null;
                                }
                                Q4.presentFragment(new v4c(2));
                                return null;
                            }
                            e eVar3 = Q4;
                            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                j0(tL_error.text, eVar3);
                                return null;
                            }
                            e0(tL_error, eVar3, false, false, tLObject);
                            return null;
                        }
                        if (tLObject instanceof TLRPC.TL_messages_editMessage) {
                            if (!tL_error.text.equals("MESSAGE_NOT_MODIFIED")) {
                                if (eVar != null) {
                                    r0(eVar, null, fg6.M0(2131751229, null), null);
                                    return null;
                                }
                                t0(fg6.M0(2131751229, null), null);
                                return null;
                            }
                        } else {
                            if (z || (tLObject instanceof TL_ephemeral.TL_sendMessage) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof TLRPC.TL_messages_sendInlineBotResult) || (tLObject instanceof TLRPC.TL_messages_forwardMessages) || (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) || (tLObject instanceof TLRPC.TL_messages_sendScheduledMessages)) {
                                long m3 = z ? ai3.m(((TLRPC.TL_messages_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendMedia ? ai3.m(((TLRPC.TL_messages_sendMedia) tLObject).peer) : tLObject instanceof TL_ephemeral.TL_sendMessage ? ai3.m(((TL_ephemeral.TL_sendMessage) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendInlineBotResult ? ai3.m(((TLRPC.TL_messages_sendInlineBotResult) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_forwardMessages ? ai3.m(((TLRPC.TL_messages_forwardMessages) tLObject).to_peer) : tLObject instanceof TLRPC.TL_messages_sendMultiMedia ? ai3.m(((TLRPC.TL_messages_sendMultiMedia) tLObject).peer) : tLObject instanceof TLRPC.TL_messages_sendScheduledMessages ? ai3.m(((TLRPC.TL_messages_sendScheduledMessages) tLObject).peer) : 0L;
                                String str4 = tL_error.text;
                                if (str4 == null || !str4.startsWith("CHAT_SEND_") || !tL_error.text.endsWith("FORBIDDEN")) {
                                    String str5 = tL_error.text;
                                    str5.getClass();
                                    switch (str5) {
                                        case "USER_BANNED_IN_CHANNEL":
                                            yt7.f(i).k(i2, 5);
                                            break;
                                        case "PEER_FLOOD":
                                            yt7.f(i).k(i2, 0);
                                            break;
                                        case "SCHEDULE_TOO_MUCH":
                                            t0(fg6.M0(2131748273, null), eVar);
                                            break;
                                    }
                                    return null;
                                }
                                String str6 = tL_error.text;
                                TLRPC.Chat M02 = m3 < 0 ? qh7.s1(i).M0(Long.valueOf(-m3)) : null;
                                String str7 = tL_error.text;
                                str7.getClass();
                                switch (str7.hashCode()) {
                                    case -1813346101:
                                        if (str7.equals("CHAT_SEND_VOICES_FORBIDDEN")) {
                                            break;
                                        }
                                        break;
                                    case -1755013292:
                                        if (str7.equals("CHAT_SEND_PLAIN_FORBIDDEN")) {
                                            break;
                                        }
                                        break;
                                    case -1463451737:
                                        if (str7.equals("CHAT_SEND_AUDIOS_FORBIDDEN")) {
                                            break;
                                        }
                                        break;
                                    case -446466679:
                                        if (str7.equals("CHAT_SEND_POLL_FORBIDDEN")) {
                                            c = 3;
                                            break;
                                        }
                                        break;
                                    case 469767429:
                                        if (str7.equals("CHAT_SEND_DOCS_FORBIDDEN")) {
                                            c = 4;
                                            break;
                                        }
                                        break;
                                    case 788688112:
                                        if (str7.equals("CHAT_SEND_ROUNDVIDEOS_FORBIDDEN")) {
                                            break;
                                        }
                                        break;
                                    case 963091938:
                                        if (str7.equals("CHAT_SEND_VIDEOS_FORBIDDEN")) {
                                            c = 6;
                                            break;
                                        }
                                        break;
                                    case 1100757753:
                                        if (str7.equals("CHAT_SEND_GIFS_FORBIDDEN")) {
                                            c = 7;
                                            break;
                                        }
                                        break;
                                    case 1146489803:
                                        if (str7.equals("CHAT_SEND_PHOTOS_FORBIDDEN")) {
                                            break;
                                        }
                                        break;
                                    case 1701620704:
                                        if (str7.equals("CHAT_SEND_STICKERS_FORBIDDEN")) {
                                            c = '\t';
                                            break;
                                        }
                                        break;
                                }
                                /*  JADX ERROR: Method code generation error
                                    java.lang.NullPointerException: Switch insn not found in header
                                    	at java.base/java.util.Objects.requireNonNull(Objects.java:246)
                                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:84)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
                                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
                                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                    	at jadx.core.ProcessClass.process(ProcessClass.java:79)
                                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
                                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
                                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
                                    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
                                    */
                                /*
                                    Method dump skipped, instructions count: 2628
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: xj.c0(int, org.telegram.tgnet.TLRPC$TL_error, org.telegram.ui.ActionBar.e, org.telegram.tgnet.TLObject, java.lang.Object[]):wd");
                            }

                            public static void d(ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i = 1;
                                int i2 = calendar.get(1);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(5);
                                ww7Var3.setMinValue(i2);
                                int value = ww7Var3.getValue();
                                ww7Var2.setMinValue(value == i2 ? i3 : 0);
                                int value2 = ww7Var2.getValue();
                                if (value == i2 && value2 == i3) {
                                    i = i4;
                                }
                                ww7Var.setMinValue(i);
                            }

                            public static void d0(Context context, nvb nvbVar, String str, TLRPC.WebPage webPage, final mkc mkcVar, x72 x72Var) {
                                Activity X = ul.X(context);
                                final View currentFocus = X != null ? X.getCurrentFocus() : null;
                                final wd[] wdVarArr = new wd[1];
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
                                String M0 = fg6.M0(2131746828, null);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = M0;
                                wdVar.U = fg6.M0(2131746829, null);
                                final bj bjVar = new bj(context);
                                bjVar.setTextSize(1, 16.0f);
                                int i = svb.j5;
                                qwb.X(bjVar, i, nvbVar);
                                qwb.D(bjVar, svb.Mi, nvbVar);
                                bjVar.setHint(fg6.M0(2131746827, null));
                                bjVar.setInputType(17);
                                bjVar.setImeOptions(6);
                                bjVar.setMaxLines(10);
                                bjVar.setSingleLine(false);
                                bjVar.setPadding(ul.M(16.0f), ul.M(13.0f), ul.M(16.0f), ul.M(13.0f));
                                bjVar.setCursorWidth(1.5f);
                                bjVar.B(svb.q6, nvbVar);
                                if (str != null) {
                                    bjVar.setText(str);
                                    bjVar.setSelection(str.length());
                                }
                                bjVar.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: vg
                                    @Override // android.widget.TextView.OnEditorActionListener
                                    public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                                        if (i2 != 6) {
                                            return false;
                                        }
                                        bj bjVar2 = bj.this;
                                        String trim = bjVar2.getText().toString().trim();
                                        if (!(TextUtils.isEmpty(trim) ? false : xj.a.matcher(trim.trim()).matches())) {
                                            ul.B3(bjVar2);
                                            return true;
                                        }
                                        mkcVar.a(trim);
                                        wd wdVar2 = wdVarArr[0];
                                        if (wdVar2 != null) {
                                            wdVar2.dismiss();
                                        }
                                        View view = currentFocus;
                                        if (view != null) {
                                            view.requestFocus();
                                        }
                                        return true;
                                    }
                                });
                                ShapeDrawable b0 = svb.b0(ul.M(22.0f), svb.r1(0.06f, svb.w0(i, nvbVar)));
                                mwb K = qwb.K(0.06f, i);
                                bjVar.setBackground(b0);
                                qwb.j(bjVar, b0, K, null, nvbVar);
                                LinearLayout j = to9.j(context, 1);
                                j.addView(bjVar, n0f.k(24.0f, 4.0f, 24.0f, 9.0f, -1, -2));
                                int i2 = m6d.f;
                                if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                    m6d m6dVar = new m6d(context, nvbVar);
                                    m6dVar.setWebPage(webPage);
                                    j.addView(m6dVar, n0f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                }
                                alertDialog$Builder.b();
                                alertDialog$Builder.n(j);
                                wdVar.a = Math.min(ul.M(320.0f), (ul.q.x * 85) / 100);
                                alertDialog$Builder.j(fg6.M0(2131751312, null), new o(bjVar, mkcVar, (byte) 8));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), new pg((byte) 7));
                                if (x72Var != null) {
                                    alertDialog$Builder.h(fg6.M0(2131751556, null), new m0(x72Var, (byte) 13));
                                }
                                wdVarArr[0] = wdVar;
                                wdVar.k0 = false;
                                wdVar.setOnDismissListener(new o1(bjVar, (byte) 2));
                                wdVarArr[0].setOnShowListener(new wg(bjVar, b));
                                wdVarArr[0].show();
                                TextView textView = (TextView) wdVarArr[0].f(-3);
                                if (textView != null) {
                                    qwb.X(textView, svb.q7, null);
                                }
                            }

                            public static void e(TextView textView, ww7 ww7Var, zi ziVar, aj ajVar) {
                                int value = ww7Var.getValue();
                                int value2 = ziVar.getValue();
                                int value3 = ajVar.getValue();
                                Calendar calendar = Calendar.getInstance();
                                long currentTimeMillis = System.currentTimeMillis();
                                calendar.setTimeInMillis(currentTimeMillis);
                                calendar.add(6, value);
                                calendar.set(11, value2);
                                calendar.set(12, value3);
                                calendar.set(13, 0);
                                calendar.set(14, 0);
                                int timeInMillis = (int) ((calendar.getTimeInMillis() - currentTimeMillis) / 1000);
                                int i = timeInMillis / 86400;
                                int i2 = (timeInMillis % 86400) / 3600;
                                int i3 = (timeInMillis % 3600) / 60;
                                textView.setText(fg6.a0(null, null, 2131746849, fg6.a0(null, null, 2131746848, i > 0 ? fg6.G(i, "Days", new Object[0]) : "", i2 > 0 ? fg6.G(i2, "Hours", new Object[0]) : "", i3 > 0 ? fg6.G(i3, "Minutes", new Object[0]) : "").trim()));
                            }

                            public static void e0(TLRPC.TL_error tL_error, e eVar, boolean z, boolean z2, TLObject tLObject) {
                                AlertDialog$Builder alertDialog$Builder;
                                wd wdVar;
                                byte b;
                                if (tL_error == null || tL_error.code == 406 || tL_error.text == null || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = fg6.M0(R.string.AppName, null);
                                wdVar = alertDialog$Builder.a;
                                wdVar.S = M0;
                                String str = tL_error.text;
                                str.getClass();
                                b = 2;
                                switch (str) {
                                    case "CHANNELS_ADMIN_LOCATED_TOO_MUCH":
                                        wdVar.U = fg6.M0(2131748502, null);
                                        break;
                                    case "CHANNELS_ADMIN_PUBLIC_TOO_MUCH":
                                        wdVar.U = fg6.M0(2131746267, null);
                                        break;
                                    case "USERS_TOO_FEW":
                                        wdVar.U = fg6.M0(2131751706, null);
                                        break;
                                    case "USER_BLOCKED":
                                    case "USER_BOT":
                                    case "USER_ID_INVALID":
                                        if (!z) {
                                            wdVar.U = fg6.M0(2131749136, null);
                                            break;
                                        } else {
                                            wdVar.U = fg6.M0(2131752229, null);
                                            break;
                                        }
                                    case "USER_RESTRICTED":
                                        wdVar.U = fg6.M0(2131743325, null);
                                        break;
                                    case "PEER_FLOOD":
                                        wdVar.U = fg6.M0(2131747805, null);
                                        alertDialog$Builder.g(fg6.M0(2131748075, null), new i6(eVar, b));
                                        break;
                                    case "BOTS_TOO_MUCH":
                                        if (!z) {
                                            wdVar.U = fg6.M0(2131749134, null);
                                            break;
                                        } else {
                                            wdVar.U = fg6.M0(2131752227, null);
                                            break;
                                        }
                                    case "USER_KICKED":
                                    case "CHAT_ADMIN_BAN_REQUIRED":
                                        if (!(tLObject instanceof TLRPC.TL_channels_inviteToChannel)) {
                                            wdVar.U = fg6.M0(2131754470, null);
                                            break;
                                        } else {
                                            wdVar.U = fg6.M0(2131754357, null);
                                            break;
                                        }
                                    case "YOU_BLOCKED_USER":
                                        wdVar.U = fg6.M0(2131742342, null);
                                        break;
                                    case "USER_ADMIN_INVALID":
                                        wdVar.U = fg6.M0(2131754458, null);
                                        break;
                                    case "USERS_TOO_MUCH":
                                        if (!z) {
                                            wdVar.U = fg6.M0(2131749137, null);
                                            break;
                                        } else {
                                            wdVar.U = fg6.M0(2131752230, null);
                                            break;
                                        }
                                    case "ADMINS_TOO_MUCH":
                                        if (!z) {
                                            wdVar.U = fg6.M0(2131749135, null);
                                            break;
                                        } else {
                                            wdVar.U = fg6.M0(2131752228, null);
                                            break;
                                        }
                                    case "CHANNELS_TOO_MUCH":
                                        wdVar.S = fg6.M0(2131752241, null);
                                        if (!(tLObject instanceof TLRPC.TL_channels_createChannel)) {
                                            wdVar.U = fg6.M0(2131752242, null);
                                            break;
                                        } else {
                                            wdVar.U = fg6.M0(2131752243, null);
                                            break;
                                        }
                                    case "USER_CHANNELS_TOO_MUCH":
                                        wdVar.S = fg6.M0(2131752241, null);
                                        wdVar.U = fg6.M0(2131743354, null);
                                        break;
                                    case "USER_NOT_MUTUAL_CONTACT":
                                        if (!z) {
                                            wdVar.U = fg6.M0(2131749133, null);
                                            break;
                                        } else {
                                            wdVar.U = fg6.M0(2131752226, null);
                                            break;
                                        }
                                    case "CHAT_ADMIN_INVITE_REQUIRED":
                                        wdVar.U = fg6.M0(2131754469, null);
                                        break;
                                    case "USER_PRIVACY_RESTRICTED":
                                        if (!z2) {
                                            if (!z) {
                                                wdVar.U = fg6.M0(2131748856, null);
                                                break;
                                            } else {
                                                wdVar.U = fg6.M0(2131748859, null);
                                                break;
                                            }
                                        } else {
                                            wdVar.U = fg6.M0(2131748858, null);
                                            break;
                                        }
                                    case "USER_ALREADY_PARTICIPANT":
                                        wdVar.S = fg6.M0(2131742900, null);
                                        wdVar.U = fg6.M0(2131742970, null);
                                        break;
                                    default:
                                        wdVar.U = fg6.M0(2131751063, null) + "\n" + tL_error.text;
                                        break;
                                }
                                f10.u(null, 2131747506, alertDialog$Builder, null);
                            }

                            public static void f(int i, TLRPC.Chat chat, TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers) {
                                TLRPC.User user;
                                if (tL_messages_invitedUsers == null || tL_messages_invitedUsers.missing_invitees.isEmpty() || chat == null) {
                                    return;
                                }
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList<TLRPC.TL_missingInvitee> arrayList4 = tL_messages_invitedUsers.missing_invitees;
                                int size = arrayList4.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    TLRPC.TL_missingInvitee tL_missingInvitee = arrayList4.get(i2);
                                    i2++;
                                    TLRPC.TL_missingInvitee tL_missingInvitee2 = tL_missingInvitee;
                                    if (tL_messages_invitedUsers.updates != null) {
                                        for (int i3 = 0; i3 < tL_messages_invitedUsers.updates.users.size(); i3++) {
                                            user = tL_messages_invitedUsers.updates.users.get(i3);
                                            if (user.id == tL_missingInvitee2.user_id) {
                                                break;
                                            }
                                        }
                                    }
                                    user = null;
                                    if (user == null) {
                                        user = qh7.s1(i).X1(Long.valueOf(tL_missingInvitee2.user_id));
                                    }
                                    if (user != null) {
                                        arrayList.add(user);
                                        if (tL_missingInvitee2.premium_required_for_pm) {
                                            arrayList2.add(Long.valueOf(user.id));
                                        }
                                        if (tL_missingInvitee2.premium_would_allow_invite) {
                                            arrayList3.add(Long.valueOf(user.id));
                                        }
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    return;
                                }
                                ul.f3(new hc7(i, (Object) chat, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 1), 200L);
                            }

                            public static wd f0(Activity activity, String str, CharSequence charSequence, CharSequence charSequence2, String str2, mkc mkcVar, nvb nvbVar, boolean z) {
                                if (activity == null) {
                                    mkcVar.a(Boolean.FALSE);
                                    return null;
                                }
                                byte b = 0;
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, activity);
                                byte b2 = 1;
                                ni2[] ni2VarArr = new ni2[1];
                                boolean[] zArr = {false};
                                zb zbVar = new zb(activity, (byte) 10);
                                yt7.i(zbVar);
                                qwb.X(zbVar, svb.j5, nvbVar);
                                zbVar.setTextSize(1, 16.0f);
                                zbVar.setGravity((fg6.a0 ? 5 : 3) | 48);
                                zbVar.setText(charSequence);
                                gi giVar = new gi(activity, ni2VarArr, b2);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.H = (byte) 6;
                                alertDialog$Builder.n(giVar);
                                TextView textView = new TextView(activity);
                                xg4.w(textView, svb.E8, nvbVar, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((fg6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(str);
                                giVar.addView(textView, n0f.d(-1, -2.0f, (fg6.a0 ? 5 : 3) | 48, 24.0f, 8.0f, 24.0f, 0.0f));
                                giVar.addView(zbVar, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 6.0f));
                                if (!TextUtils.isEmpty(charSequence2)) {
                                    ni2 ni2Var = new ni2(1, nvbVar, activity);
                                    ni2VarArr[0] = ni2Var;
                                    int i = svb.i6;
                                    kg0 f0 = svb.f0(svb.w0(i, nvbVar), 7, ul.M(12.0f));
                                    mwb M = qwb.M(i);
                                    ni2Var.setBackground(f0);
                                    qwb.j(ni2Var, f0, null, M, nvbVar);
                                    ni2VarArr[0].setMultiline(true);
                                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ni2VarArr[0].getCheckBoxView().getLayoutParams();
                                    layoutParams.topMargin = 0;
                                    layoutParams.gravity = (fg6.a0 ? 5 : 3) | 16;
                                    ni2VarArr[0].getCheckBoxView().setLayoutParams(layoutParams);
                                    ni2VarArr[0].e(charSequence2, "", false, false, false);
                                    ni2VarArr[0].setPadding(fg6.a0 ? ul.M(4.0f) : 0, ul.M(12.0f), fg6.a0 ? 0 : ul.M(4.0f), ul.M(12.0f));
                                    giVar.addView(ni2VarArr[0], n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 0.0f));
                                    ni2VarArr[0].setOnClickListener(new re(zArr, b));
                                }
                                alertDialog$Builder.j(str2, new se(b, mkcVar, zArr));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                if (z) {
                                    wdVar.V0 = true;
                                }
                                wdVar.show();
                                return wdVar;
                            }

                            public static boolean g(TextView textView, TextView textView2, long j, long j2, int i, ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3) {
                                long j3;
                                int i2;
                                long j4;
                                int i3;
                                int i4;
                                int i5;
                                boolean z;
                                boolean z2;
                                String G;
                                int value = ww7Var.getValue();
                                int value2 = ww7Var2.getValue();
                                int value3 = ww7Var3.getValue();
                                Calendar calendar = Calendar.getInstance();
                                long currentTimeMillis = System.currentTimeMillis();
                                calendar.setTimeInMillis(currentTimeMillis);
                                int i6 = calendar.get(1);
                                calendar.get(6);
                                if (j2 > 0) {
                                    i2 = i6;
                                    calendar.setTimeInMillis((j2 * 1000) + currentTimeMillis);
                                    calendar.set(11, 23);
                                    calendar.set(12, 59);
                                    calendar.set(13, 59);
                                    calendar.set(14, 0);
                                    j3 = currentTimeMillis;
                                    i3 = (int) ChronoUnit.DAYS.between(Instant.ofEpochMilli(currentTimeMillis).atZone(ZoneId.systemDefault()).f(), Instant.ofEpochMilli(calendar.getTimeInMillis()).atZone(ZoneId.systemDefault()).f());
                                    j4 = calendar.getTimeInMillis();
                                    i4 = 23;
                                    i5 = 59;
                                } else {
                                    j3 = currentTimeMillis;
                                    i2 = i6;
                                    j4 = j2;
                                    i3 = 0;
                                    i4 = 0;
                                    i5 = 0;
                                }
                                int i7 = i5;
                                long millis = j > 0 ? TimeUnit.SECONDS.toMillis(j) : 60000L;
                                long j5 = j3 + millis;
                                calendar.setTimeInMillis(j5);
                                int i8 = calendar.get(11);
                                int i9 = calendar.get(12);
                                long j6 = j4;
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                calendar.add(6, value);
                                calendar.set(11, value2);
                                calendar.set(12, value3);
                                calendar.set(13, 0);
                                calendar.set(14, 0);
                                long timeInMillis = calendar.getTimeInMillis();
                                ww7Var.setMinValue(0);
                                if (j6 > 0) {
                                    ww7Var.setMaxValue(i3);
                                }
                                int value4 = ww7Var.getValue();
                                ww7Var2.setMinValue(value4 == 0 ? i8 : 0);
                                if (j6 > 0) {
                                    ww7Var2.setMaxValue(value4 == i3 ? i4 : 23);
                                }
                                int value5 = ww7Var2.getValue();
                                ww7Var3.setMinValue((value4 == 0 && value5 == i8) ? i9 : 0);
                                if (j6 > 0) {
                                    ww7Var3.setMaxValue((value4 == i3 && value5 == i4) ? i7 : 59);
                                }
                                int value6 = ww7Var3.getValue();
                                if (timeInMillis <= j5) {
                                    calendar.setTimeInMillis(j5);
                                } else if (j6 > 0 && timeInMillis > j6) {
                                    calendar.setTimeInMillis(j6);
                                }
                                int i10 = calendar.get(1);
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                calendar.add(6, value4);
                                calendar.set(11, value5);
                                calendar.set(12, value6);
                                calendar.set(13, 0);
                                calendar.set(14, 0);
                                long timeInMillis2 = calendar.getTimeInMillis();
                                if (textView != null) {
                                    textView.setText(fg6.D0().w0((i * 3) + (value4 == 0 ? 0 : i2 == i10 ? 1 : 2)).format(timeInMillis2));
                                }
                                if (textView2 != null) {
                                    int i11 = (int) ((timeInMillis2 - j3) / 1000);
                                    if (i11 > 86400) {
                                        z2 = false;
                                        G = fg6.G(Math.round(i11 / 86400.0f), "DaysSchedule", new Object[0]);
                                    } else {
                                        z2 = false;
                                        z2 = false;
                                        z2 = false;
                                        G = i11 >= 3600 ? fg6.G(Math.round(i11 / 3600.0f), "HoursSchedule", new Object[0]) : i11 >= 60 ? fg6.G(Math.round(i11 / 60.0f), "MinutesSchedule", new Object[0]) : fg6.G(i11, "SecondsSchedule", new Object[0]);
                                    }
                                    if (textView2.getTag() != null) {
                                        z = true;
                                        Object[] objArr = new Object[1];
                                        objArr[z2 ? 1 : 0] = G;
                                        textView2.setText(fg6.a0("VoipChannelScheduleInfo", null, 2131743057, objArr));
                                    } else {
                                        z = true;
                                        Object[] objArr2 = new Object[1];
                                        objArr2[z2 ? 1 : 0] = G;
                                        textView2.setText(fg6.a0("VoipGroupScheduleInfo", null, 2131742936, objArr2));
                                    }
                                } else {
                                    z = true;
                                    z2 = false;
                                }
                                return timeInMillis - j3 > millis ? z : z2;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
                            /* JADX WARN: Removed duplicated region for block: B:36:0x01c1  */
                            /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:40:0x012b  */
                            /* JADX WARN: Type inference failed for: r0v36, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r0v37, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r0v38, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r10v0, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
                            /* JADX WARN: Type inference failed for: r13v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
                            /* JADX WARN: Type inference failed for: r14v15 */
                            /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.String, nvb, td] */
                            /* JADX WARN: Type inference failed for: r14v7 */
                            /* JADX WARN: Type inference failed for: r16v1 */
                            /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
                            /* JADX WARN: Type inference failed for: r16v3 */
                            /* JADX WARN: Type inference failed for: r17v0, types: [ni2] */
                            /* JADX WARN: Type inference failed for: r23v0, types: [ni2] */
                            /* JADX WARN: Type inference failed for: r29v0, types: [org.telegram.ui.ActionBar.e] */
                            /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
                            /* JADX WARN: Type inference failed for: r9v0 */
                            /* JADX WARN: Type inference failed for: r9v1 */
                            /* JADX WARN: Type inference failed for: r9v5, types: [ni2[]] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void g0(e eVar, long j, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final boolean z, TLRPC.ChatFull chatFull, final zj7 zj7Var, nvb nvbVar) {
                                long j2;
                                boolean z2;
                                String str;
                                String M0;
                                ?? r9;
                                ?? r14;
                                TextView textView;
                                String str2;
                                if (eVar.getParentActivity() == null) {
                                    return;
                                }
                                final k5 accountInstance = eVar.getAccountInstance();
                                ?? alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, eVar.getParentActivity());
                                SharedPreferences sharedPreferences = qh7.s1(eVar.getCurrentAccount()).Z3;
                                int i = 1;
                                if (encryptedChat == null) {
                                    j2 = j;
                                    if (!ez6.v("dialog_bar_report", j2, sharedPreferences, false)) {
                                        z2 = false;
                                        wd wdVar = alertDialog$Builder.a;
                                        if (user == null) {
                                            wdVar.S = fg6.a0("BlockUserTitle", null, 2131753670, ijc.k(user, true));
                                            wdVar.U = ul.U2(fg6.a0("BlockUserAlert", null, 2131753676, ijc.k(user, true)));
                                            String M02 = fg6.M0(2131753678, null);
                                            int i2 = 2;
                                            r9 = new ni2[2];
                                            int i3 = 0;
                                            ?? linearLayout = new LinearLayout(eVar.getParentActivity());
                                            linearLayout.setOrientation(1);
                                            int i4 = 0;
                                            while (i4 < i2) {
                                                if (i4 != 0 || z2) {
                                                    ni2 ni2Var = new ni2(i, nvbVar, eVar.getParentActivity());
                                                    r9[i4] = ni2Var;
                                                    ni2Var.setBackgroundDrawable(svb.M0(i3));
                                                    r9[i4].setTag(Integer.valueOf(i4));
                                                    if (i4 == 0) {
                                                        r9[i4].e(fg6.M0(2131751460, null), "", true, false, false);
                                                        str2 = M02;
                                                    } else {
                                                        str2 = M02;
                                                        r9[i4].e(fg6.a0("DeleteThisChat", null, 2131751440, new Object[i3]), "", true, false, false);
                                                    }
                                                    byte b = 0;
                                                    r9[i4].setPadding(fg6.a0 ? ul.M(16.0f) : ul.M(8.0f), 0, fg6.a0 ? ul.M(8.0f) : ul.M(16.0f), 0);
                                                    linearLayout.addView(r9[i4], n0f.o(-1, -2));
                                                    r9[i4].setOnClickListener(new xe(r9, b));
                                                } else {
                                                    str2 = M02;
                                                }
                                                i4++;
                                                M02 = str2;
                                                i = 1;
                                                i2 = 2;
                                                i3 = 0;
                                            }
                                            alertDialog$Builder.n(linearLayout);
                                            M0 = M02;
                                            r14 = 0;
                                        } else {
                                            if (chat == null || !z) {
                                                str = null;
                                                str = null;
                                                wdVar.S = fg6.M0(2131745873, null);
                                                if (!se2.T(chat) || chat.megagroup) {
                                                    wdVar.U = fg6.M0(2131745877, null);
                                                } else {
                                                    wdVar.U = fg6.M0(2131745878, null);
                                                }
                                            } else {
                                                wdVar.S = fg6.M0(2131745862, null);
                                                if (chatFull != null) {
                                                    TLRPC.ChannelLocation channelLocation = chatFull.location;
                                                    if (channelLocation instanceof TLRPC.TL_channelLocation) {
                                                        str = null;
                                                        wdVar.U = ul.U2(fg6.a0("ReportUnrelatedGroupText", null, 2131745861, ((TLRPC.TL_channelLocation) channelLocation).address));
                                                    }
                                                }
                                                str = null;
                                                wdVar.U = fg6.M0(2131745860, null);
                                            }
                                            M0 = fg6.M0(2131745903, str);
                                            r9 = str;
                                            r14 = str;
                                        }
                                        final ni2[] ni2VarArr = r9;
                                        final long j3 = j2;
                                        alertDialog$Builder.j(M0, new td() { // from class: ye
                                            @Override // td
                                            public final void r(wd wdVar2, int i5) {
                                                ni2 ni2Var2;
                                                TLRPC.User user2 = TLRPC.User.this;
                                                k5 k5Var = accountInstance;
                                                if (user2 != null) {
                                                    qh7.s1(k5Var.a).u(user2.id);
                                                }
                                                ni2[] ni2VarArr2 = ni2VarArr;
                                                long j4 = j3;
                                                TLRPC.Chat chat2 = chat;
                                                if (ni2VarArr2 == null || ((ni2Var2 = ni2VarArr2[0]) != null && ni2Var2.b())) {
                                                    qh7.s1(k5Var.a).A4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                                }
                                                zj7 zj7Var2 = zj7Var;
                                                if (ni2VarArr2 != null && !ni2VarArr2[1].b()) {
                                                    zj7Var2.a(0);
                                                    return;
                                                }
                                                if (chat2 == null) {
                                                    qh7.s1(k5Var.a).V(0, j4, false);
                                                } else if (se2.r0(chat2)) {
                                                    qh7.s1(k5Var.a).V(0, j4, false);
                                                } else {
                                                    int i6 = k5Var.a;
                                                    qh7.s1(i6).d0(-j4, qh7.s1(i6).X1(Long.valueOf(uic.h(i6).e())));
                                                }
                                                zj7Var2.a(1);
                                            }
                                        });
                                        alertDialog$Builder.g(fg6.M0(2131752563, r14), r14);
                                        eVar.showDialog(wdVar);
                                        textView = (TextView) wdVar.f(-1);
                                        if (textView == null) {
                                            qwb.X(textView, svb.q7, r14);
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    j2 = j;
                                }
                                z2 = true;
                                wd wdVar2 = alertDialog$Builder.a;
                                if (user == null) {
                                }
                                final ni2[] ni2VarArr2 = r9;
                                final long j32 = j2;
                                alertDialog$Builder.j(M0, new td() { // from class: ye
                                    @Override // td
                                    public final void r(wd wdVar22, int i5) {
                                        ni2 ni2Var2;
                                        TLRPC.User user2 = TLRPC.User.this;
                                        k5 k5Var = accountInstance;
                                        if (user2 != null) {
                                            qh7.s1(k5Var.a).u(user2.id);
                                        }
                                        ni2[] ni2VarArr22 = ni2VarArr2;
                                        long j4 = j32;
                                        TLRPC.Chat chat2 = chat;
                                        if (ni2VarArr22 == null || ((ni2Var2 = ni2VarArr22[0]) != null && ni2Var2.b())) {
                                            qh7.s1(k5Var.a).A4(j4, user2, chat2, encryptedChat, chat2 != null && z);
                                        }
                                        zj7 zj7Var2 = zj7Var;
                                        if (ni2VarArr22 != null && !ni2VarArr22[1].b()) {
                                            zj7Var2.a(0);
                                            return;
                                        }
                                        if (chat2 == null) {
                                            qh7.s1(k5Var.a).V(0, j4, false);
                                        } else if (se2.r0(chat2)) {
                                            qh7.s1(k5Var.a).V(0, j4, false);
                                        } else {
                                            int i6 = k5Var.a;
                                            qh7.s1(i6).d0(-j4, qh7.s1(i6).X1(Long.valueOf(uic.h(i6).e())));
                                        }
                                        zj7Var2.a(1);
                                    }
                                });
                                alertDialog$Builder.g(fg6.M0(2131752563, r14), r14);
                                eVar.showDialog(wdVar2);
                                textView = (TextView) wdVar2.f(-1);
                                if (textView == null) {
                                }
                            }

                            public static boolean h(Context context, int i, long j, boolean z) {
                                TLRPC.Chat M0;
                                if (!ai3.y(j) || (M0 = qh7.s1(i).M0(Long.valueOf(-j))) == null || !M0.slowmode_enabled || se2.N(M0)) {
                                    return false;
                                }
                                if (!z) {
                                    TLRPC.ChatFull N0 = qh7.s1(i).N0(M0.id);
                                    if (N0 == null) {
                                        N0 = gk7.a0(i).F0(M0.id, se2.T(M0), new CountDownLatch(1), false, false, 0);
                                    }
                                    if (N0 != null && N0.slowmode_next_send_date >= ConnectionsManager.getInstance(i).getCurrentTime()) {
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    return false;
                                }
                                K(context, M0.title, fg6.M0(2131744975, null)).o();
                                return true;
                            }

                            public static void h0(gw1 gw1Var, k97 k97Var, long j, nvb nvbVar, nn1 nn1Var) {
                                if (gw1Var.getParentActivity() == null || k97Var == null) {
                                    return;
                                }
                                k5 accountInstance = gw1Var.getAccountInstance();
                                TLRPC.User X1 = j > 0 ? qh7.s1(accountInstance.a).X1(Long.valueOf(j)) : null;
                                TLRPC.Chat M0 = j < 0 ? qh7.s1(accountInstance.a).M0(Long.valueOf(-j)) : null;
                                if (X1 == null && M0 == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, gw1Var.getParentActivity());
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.N0 = false;
                                wdVar.O = new o1(nn1Var, (byte) 3);
                                wdVar.S = fg6.M0(2131753677, null);
                                byte b = 1;
                                if (X1 != null) {
                                    wdVar.U = ul.U2(fg6.a0("BlockUserReplyAlert", null, 2131753671, ijc.k(X1, true)));
                                } else {
                                    wdVar.U = ul.U2(fg6.a0("BlockUserReplyAlert", null, 2131753671, M0.title));
                                }
                                LinearLayout linearLayout = new LinearLayout(gw1Var.getParentActivity());
                                linearLayout.setOrientation(1);
                                ni2[] ni2VarArr = {new ni2(1, nvbVar, gw1Var.getParentActivity())};
                                ni2VarArr[0].setBackgroundDrawable(svb.M0(false));
                                ni2VarArr[0].setTag(0);
                                ni2VarArr[0].e(fg6.M0(2131751460, null), "", true, false, false);
                                ni2VarArr[0].setPadding(fg6.a0 ? ul.M(16.0f) : ul.M(8.0f), 0, fg6.a0 ? ul.M(8.0f) : ul.M(16.0f), 0);
                                linearLayout.addView(ni2VarArr[0], n0f.o(-1, -2));
                                ni2VarArr[0].setOnClickListener(new xe(ni2VarArr, b));
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(fg6.M0(2131753680, null), new yh(X1, accountInstance, gw1Var, M0, k97Var, ni2VarArr, nvbVar));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                gw1Var.showDialog(wdVar);
                                TextView textView = (TextView) wdVar.f(-1);
                                if (textView != null) {
                                    qwb.X(textView, svb.q7, null);
                                }
                            }

                            public static wd i(Activity activity, tj tjVar) {
                                if (uic.c() < 2) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                wd wdVar = alertDialog$Builder.a;
                                ed edVar = wdVar.J0;
                                wd[] wdVarArr = new wd[1];
                                LinearLayout l = gu2.l(activity, 1);
                                int i = 0;
                                while (true) {
                                    byte b = 4;
                                    if (i >= 4) {
                                        wdVar.S = fg6.M0(2131745344, null);
                                        alertDialog$Builder.n(l);
                                        alertDialog$Builder.j(fg6.M0(2131752563, null), null);
                                        wdVarArr[0] = wdVar;
                                        return wdVar;
                                    }
                                    if (uic.h(i).f() != null) {
                                        l5 l5Var = new l5(activity, false);
                                        l5Var.f = i;
                                        TLRPC.User f = uic.h(i).f();
                                        uc0 uc0Var = l5Var.e;
                                        uc0Var.q(f);
                                        l5Var.a.l(nx2.m(0, f.first_name, f.last_name), false);
                                        gf0 gf0Var = l5Var.c;
                                        gf0Var.getImageReceiver().d = i;
                                        gf0Var.g(f, uc0Var);
                                        l5Var.d.setVisibility(4);
                                        l5Var.setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
                                        l5Var.setBackgroundDrawable(svb.M0(false));
                                        l.addView(l5Var, n0f.o(-1, 50));
                                        l5Var.setOnClickListener(new c0(wdVarArr, edVar, tjVar, b));
                                    }
                                    i++;
                                }
                            }

                            public static void i0(Context context, int i, long j) {
                                qy0 h = to9.h(1, null, context, false);
                                LinearLayout j2 = to9.j(context, 1);
                                j2.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(8.0f));
                                FrameLayout frameLayout = new FrameLayout(context);
                                frameLayout.setClipChildren(false);
                                frameLayout.setClipToPadding(false);
                                j2.addView(frameLayout, n0f.t(-1, 92, 17, 0, 0, 0, 0));
                                FrameLayout frameLayout2 = new FrameLayout(context);
                                ImageView imageView = new ImageView(context);
                                imageView.setScaleType(ImageView.ScaleType.CENTER);
                                imageView.setImageResource(R.drawable.story_link);
                                imageView.setScaleX(2.0f);
                                imageView.setScaleY(2.0f);
                                frameLayout2.addView(imageView, n0f.e(-1, -1, 17));
                                int M = ul.M(80.0f);
                                int i2 = svb.Di;
                                ShapeDrawable K = svb.K(M, svb.x0(null, i2, false));
                                mwb M2 = qwb.M(i2);
                                frameLayout2.setBackground(K);
                                qwb.j(frameLayout2, K, M2, null, null);
                                frameLayout.addView(frameLayout2, n0f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
                                TextView textView = new TextView(context);
                                int i3 = svb.G6;
                                xg4.w(textView, i3, null, 1, 20.0f);
                                textView.setText(fg6.M0(2131752598, null));
                                textView.setGravity(17);
                                TextView m = er8.m(j2, textView, n0f.k(32.0f, 16.0f, 32.0f, 8.0f, -1, -2), context);
                                qwb.X(m, i3, null);
                                m.setTextSize(1, 14.0f);
                                to9.r(null, null, 2131752599, new Object[]{ai3.k(i, j)}, m);
                                m.setGravity(17);
                                j2.addView(m, n0f.k(32.0f, 0.0f, 32.0f, 18.0f, -1, -2));
                                g61 g61Var = new g61(null, context, true);
                                g61Var.i(fg6.M0(2131752600, null), false, true);
                                j2.addView(g61Var, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
                                h.N = j2;
                                g61Var.setOnClickListener(new xh(i, g61Var, h, j));
                                h.F();
                                h.show();
                            }

                            public static wd j(Context context, nvb nvbVar) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
                                String M0 = fg6.M0(2131754228, null);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.U = M0;
                                int i = svb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_apk, 72, svb.x0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.j(fg6.M0(2131746975, null), new eh(context, (byte) 0));
                                alertDialog$Builder.g(fg6.M0(2131751730, null), null);
                                return wdVar;
                            }

                            public static void j0(String str, e eVar) {
                                if (str == null || !str.startsWith("FLOOD_WAIT") || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                int intValue = Utilities.z(str).intValue();
                                String G = intValue < 60 ? fg6.G(intValue, "Seconds", new Object[0]) : fg6.G(intValue / 60, "Minutes", new Object[0]);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = fg6.M0(R.string.AppName, null);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = M0;
                                wdVar.U = fg6.a0("FloodWaitTime", null, 2131750639, G);
                                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                eVar.showDialog(wdVar, true, null);
                            }

                            public static void k(Context context, nvb nvbVar, vj vjVar) {
                                int x0;
                                int x02;
                                int x03;
                                int x04;
                                int x05;
                                if (context == null) {
                                    return;
                                }
                                boolean z = false;
                                int i = svb.j5;
                                if (nvbVar != null) {
                                    x0 = nvbVar.g(i);
                                    x02 = nvbVar.g(svb.h5);
                                    nvbVar.g(svb.yj);
                                    nvbVar.g(svb.Cj);
                                    nvbVar.g(svb.E8);
                                    nvbVar.g(svb.G8);
                                    nvbVar.g(svb.i6);
                                    x03 = nvbVar.g(svb.Hi);
                                    x04 = nvbVar.g(svb.Di);
                                    x05 = nvbVar.g(svb.Fi);
                                } else {
                                    x0 = svb.x0(null, i, false);
                                    x02 = svb.x0(null, svb.h5, false);
                                    svb.x0(null, svb.yj, false);
                                    svb.x0(null, svb.Cj, false);
                                    svb.x0(null, svb.E8, false);
                                    svb.x0(null, svb.G8, false);
                                    svb.x0(null, svb.i6, false);
                                    x03 = svb.x0(null, svb.Hi, false);
                                    x04 = svb.x0(null, svb.Di, false);
                                    x05 = svb.x0(null, svb.Fi, false);
                                }
                                int i2 = x04;
                                int i3 = x05;
                                int i4 = x02;
                                int i5 = x03;
                                in6 in6Var = new in6(context, nvbVar);
                                ((qy0) in6Var.a).u0 = false;
                                int[] iArr = {0, 1440, 2880, 4320, 5760, 7200, 8640, 10080, 20160, 30240, 44640, 89280, 133920, 178560, 223200, 267840, 525600};
                                ej ejVar = new ej(context, nvbVar, iArr);
                                ejVar.setMinValue(0);
                                ejVar.setMaxValue(16);
                                ejVar.setTextColor(x0);
                                ejVar.setValue(0);
                                byte b = 0;
                                ejVar.setFormatter(new dh(iArr, b));
                                fj fjVar = new fj(context, ejVar, b);
                                boolean z2 = true;
                                fjVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                fjVar.addView(frameLayout, n0f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(fg6.M0(2131753862, null));
                                textView.setTextColor(x0);
                                gu2.s(textView, 1, 20.0f);
                                frameLayout.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new r8((byte) 9));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                fjVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                gj gjVar = new gj(context, z2, z2, z, (byte) 0);
                                linearLayout.addView(ejVar, n0f.l(1.0f, 0, yt7.s4));
                                gjVar.setPadding(0, 0, 0, 0);
                                gjVar.setGravity(17);
                                gjVar.setTextColor(i5);
                                gjVar.setTextSize(ul.M(14.0f));
                                gjVar.setTypeface(ul.o());
                                int M = ul.M(8.0f);
                                gjVar.setBackgroundDrawable(svb.i0(M, M, M, M, i2, i3, i3));
                                fjVar.addView(gjVar, n0f.t(-1, 48, 83, 16, 15, 16, 16));
                                gjVar.setText(fg6.M0(2131751392, null));
                                ejVar.setOnValueChangedListener(new m0(gjVar, (byte) 14));
                                gjVar.setOnClickListener(new qg((Object) iArr, (Object) ejVar, (Object) vjVar, (Object) in6Var, (byte) 1));
                                qy0 qy0Var = (qy0) in6Var.a;
                                qy0Var.N = fjVar;
                                qy0Var.show();
                                qy0Var.o0(i4);
                                qy0Var.G(i4);
                            }

                            public static void k0(Context context, nvb nvbVar, int i, TL_stars.StarGift starGift, long j, Runnable runnable) {
                                TLObject b2 = qh7.s1(i).b2(j);
                                LinearLayout j2 = to9.j(context, 1);
                                j2.addView(new m1b(context, starGift, b2), n0f.t(-1, -2, 48, 0, -4, 0, 0));
                                TextView textView = new TextView(context);
                                qwb.X(textView, svb.j5, nvbVar);
                                textView.setTextSize(1, 16.0f);
                                to9.r(null, null, 2131749358, new Object[]{ai3.G(null, null, b2)}, textView);
                                j2.addView(textView, n0f.t(-1, -2, 48, 24, 0, 24, 4));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
                                alertDialog$Builder.n(j2);
                                alertDialog$Builder.j(fg6.M0(2131749359, null), new he(runnable, (byte) 1));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                alertDialog$Builder.o();
                            }

                            public static in6 l(Context context, String str, String str2, TL_account.TL_birthday tL_birthday, mkc mkcVar, Runnable runnable, boolean z, boolean z2, nvb nvbVar) {
                                if (context == null) {
                                    return null;
                                }
                                in6 in6Var = new in6(context, nvbVar);
                                byte b = 0;
                                ((qy0) in6Var.a).u0 = false;
                                ww7 ww7Var = new ww7(context, nvbVar);
                                ww7Var.setTextOffset(ul.M(10.0f));
                                ww7Var.setItemCount(5);
                                ww7 ww7Var2 = new ww7(context, nvbVar);
                                ww7Var2.setItemCount(5);
                                ww7Var2.setTextOffset(-ul.M(10.0f));
                                ww7 ww7Var3 = new ww7(context, nvbVar);
                                ww7Var3.setItemCount(5);
                                ww7Var3.setTextOffset(-ul.M(24.0f));
                                wi wiVar = new wi(context, ww7Var, ww7Var2, ww7Var3);
                                wiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                wiVar.addView(frameLayout, n0f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                xg4.w(textView, svb.j5, nvbVar, 1, 20.0f);
                                frameLayout.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new r8((byte) 1));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setGravity(17);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                wiVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                int i = calendar.get(1) - 149;
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(5);
                                int i3 = calendar.get(2);
                                int i4 = calendar.get(1);
                                int i5 = i4 + 1;
                                le leVar = new le(ww7Var3, i5, ww7Var, ww7Var2, i4, i3, i2);
                                System.currentTimeMillis();
                                xi xiVar = new xi(context);
                                linearLayout.addView(ww7Var, n0f.l(0.25f, 0, yt7.s4));
                                ww7Var.setMinValue(1);
                                ww7Var.setMaxValue(31);
                                ww7Var.setWrapSelectorWheel(false);
                                ww7Var.setFormatter(new e((byte) 16));
                                m0 m0Var = new m0(leVar, (byte) 8);
                                ww7Var.setOnScrollListener(m0Var);
                                ww7Var2.setMinValue(0);
                                ww7Var2.setMaxValue(11);
                                ww7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(ww7Var2, n0f.l(0.5f, 0, yt7.s4));
                                ww7Var2.setFormatter(new e((byte) 17));
                                ww7Var2.setOnScrollListener(m0Var);
                                ww7Var3.setMinValue(i);
                                ww7Var3.setMaxValue(i5);
                                ww7Var3.setWrapSelectorWheel(false);
                                ww7Var3.setFormatter(new me(i5, b));
                                linearLayout.addView(ww7Var3, n0f.l(0.25f, 0, yt7.s4));
                                ww7Var3.setOnScrollListener(m0Var);
                                if (tL_birthday != null) {
                                    ww7Var.setValue(tL_birthday.day);
                                    ww7Var2.setValue(tL_birthday.month - 1);
                                    if ((tL_birthday.flags & 1) != 0) {
                                        ww7Var3.setValue(tL_birthday.year);
                                    } else {
                                        ww7Var3.setValue(i5);
                                    }
                                } else {
                                    ww7Var.setValue(calendar.get(5));
                                    ww7Var2.setValue(calendar.get(2));
                                    ww7Var3.setValue(i5);
                                }
                                leVar.run();
                                if (runnable != null) {
                                    FrameLayout frameLayout2 = new FrameLayout(context);
                                    db6 db6Var = new db6(context, null);
                                    db6Var.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
                                    db6Var.setTextSize(1, 13.0f);
                                    qwb.X(db6Var, svb.q5, nvbVar);
                                    qwb.G(db6Var, svb.Xc, nvbVar);
                                    db6Var.setGravity(17);
                                    frameLayout2.addView(db6Var, n0f.e(-2, -2, 17));
                                    wiVar.addView(frameLayout2, n0f.o(-1, -2));
                                    int i6 = uic.t0;
                                    ne neVar = new ne(i6, db6Var, b);
                                    neVar.run();
                                    yt7.f(i6).h(frameLayout2, yt7.m0, new og2(neVar, (byte) 3));
                                    nx2.r(i6).D(false);
                                }
                                if (z) {
                                    g61 g61Var = new g61(nvbVar, context, false);
                                    g61Var.i(fg6.M0(2131751628, null), false, true);
                                    g61Var.setOnClickListener(new oe(ww7Var3, i5, leVar, b));
                                    wiVar.addView(g61Var, n0f.t(-1, 48, 83, 16, 15, 16, 4));
                                }
                                xiVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                                xiVar.setGravity(17);
                                qwb.X(xiVar, svb.Hi, nvbVar);
                                xiVar.setTextSize(1, 14.0f);
                                xiVar.setTypeface(ul.o());
                                xiVar.setText(str2);
                                int M = ul.M(24.0f);
                                int i7 = svb.Di;
                                int w0 = svb.w0(i7, nvbVar);
                                int i8 = svb.Fi;
                                int w02 = svb.w0(i8, nvbVar);
                                kg0 i0 = svb.i0(M, M, M, M, w0, w02, w02);
                                mwb M2 = qwb.M(i7);
                                mwb M3 = qwb.M(i8);
                                xiVar.setBackground(i0);
                                qwb.j(xiVar, i0, M2, M3, nvbVar);
                                b7f.b(xiVar, 0.02f, 1.2f);
                                wiVar.addView(xiVar, n0f.t(-1, 48, 83, 16, z ? 0 : 15, 16, z2 ? 0 : 16));
                                xiVar.setOnClickListener(new pe(ww7Var, ww7Var2, ww7Var3, i5, in6Var, mkcVar));
                                if (z2) {
                                    g61 g61Var2 = new g61(nvbVar, context, false);
                                    g61Var2.i(fg6.M0(2131753700, null), false, true);
                                    g61Var2.f();
                                    g61Var2.setOnClickListener(new t(in6Var, mkcVar, (byte) 12));
                                    wiVar.addView(g61Var2, n0f.t(-1, 48, 83, 16, 4, 16, 16));
                                }
                                ((qy0) in6Var.a).N = wiVar;
                                return in6Var;
                            }

                            public static void l0(Context context, nvb nvbVar, String str, boolean z, final fkc fkcVar) {
                                if (ul.E1(context)) {
                                    final byte b = 1;
                                    final wd[] wdVarArr = new wd[1];
                                    final byte b2 = 0;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
                                    String M0 = fg6.M0(2131747454, null);
                                    wd wdVar = alertDialog$Builder.a;
                                    wdVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(str);
                                    textView.setTextSize(1, 14.0f);
                                    int i = svb.j5;
                                    qwb.X(textView, i, nvbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(ul.M(14.0f), ul.M(12.0f), ul.M(14.0f), ul.M(12.0f));
                                    ShapeDrawable b0 = svb.b0(ul.M(22.0f), svb.r1(0.06f, svb.w0(i, nvbVar)));
                                    mwb K = qwb.K(0.06f, i);
                                    textView.setBackground(b0);
                                    qwb.j(textView, b0, K, null, nvbVar);
                                    final ni2 ni2Var = new ni2(1, nvbVar, context);
                                    ni2Var.setMultiline(true);
                                    ni2Var.getTextView().getLayoutParams().width = -1;
                                    ni2Var.getTextView().setSingleLine(false);
                                    ni2Var.getTextView().setMaxLines(3);
                                    ni2Var.getTextView().setTextSize(1, 16.0f);
                                    ni2Var.e(fg6.M0(z ? 2131752851 : 2131752850, null), "", false, false, false);
                                    ni2Var.setOnClickListener(new ee(ni2Var, b2));
                                    LinearLayout linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(1);
                                    linearLayout.addView(textView, n0f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    linearLayout.addView(ni2Var, n0f.t(-1, -2, 3, 8, 6, 8, 4));
                                    alertDialog$Builder.n(linearLayout);
                                    wdVar.a = Math.min(ul.M(320.0f), (ul.q.x * 85) / 100);
                                    alertDialog$Builder.j(fg6.M0(2131747492, null), new td() { // from class: fe
                                        @Override // td
                                        public final void r(wd wdVar2, int i2) {
                                            byte b3 = b2;
                                            wd[] wdVarArr2 = wdVarArr;
                                            ni2 ni2Var2 = ni2Var;
                                            fkc fkcVar2 = fkcVar;
                                            switch (b3) {
                                                case 0:
                                                    fkcVar2.a(Boolean.TRUE, Boolean.valueOf(ni2Var2.b()));
                                                    wd wdVar3 = wdVarArr2[0];
                                                    if (wdVar3 != null) {
                                                        wdVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    fkcVar2.a(Boolean.FALSE, Boolean.valueOf(ni2Var2.b()));
                                                    wd wdVar4 = wdVarArr2[0];
                                                    if (wdVar4 != null) {
                                                        wdVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    alertDialog$Builder.g(fg6.M0(2131752563, null), new td() { // from class: fe
                                        @Override // td
                                        public final void r(wd wdVar2, int i2) {
                                            byte b3 = b;
                                            wd[] wdVarArr2 = wdVarArr;
                                            ni2 ni2Var2 = ni2Var;
                                            fkc fkcVar2 = fkcVar;
                                            switch (b3) {
                                                case 0:
                                                    fkcVar2.a(Boolean.TRUE, Boolean.valueOf(ni2Var2.b()));
                                                    wd wdVar3 = wdVarArr2[0];
                                                    if (wdVar3 != null) {
                                                        wdVar3.dismiss();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    fkcVar2.a(Boolean.FALSE, Boolean.valueOf(ni2Var2.b()));
                                                    wd wdVar4 = wdVarArr2[0];
                                                    if (wdVar4 != null) {
                                                        wdVar4.dismiss();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    wdVarArr[0] = alertDialog$Builder.o();
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:20:0x0100  */
                            /* JADX WARN: Removed duplicated region for block: B:23:0x014f  */
                            /* JADX WARN: Removed duplicated region for block: B:26:0x015a  */
                            /* JADX WARN: Removed duplicated region for block: B:29:0x0160  */
                            /* JADX WARN: Removed duplicated region for block: B:32:0x017b  */
                            /* JADX WARN: Removed duplicated region for block: B:35:0x0182  */
                            /* JADX WARN: Removed duplicated region for block: B:38:0x0188  */
                            /* JADX WARN: Removed duplicated region for block: B:41:0x01a1  */
                            /* JADX WARN: Removed duplicated region for block: B:44:0x01cd  */
                            /* JADX WARN: Removed duplicated region for block: B:47:0x020c  */
                            /* JADX WARN: Removed duplicated region for block: B:50:0x0219  */
                            /* JADX WARN: Removed duplicated region for block: B:54:0x0256  */
                            /* JADX WARN: Removed duplicated region for block: B:57:0x0265  */
                            /* JADX WARN: Removed duplicated region for block: B:58:0x021f  */
                            /* JADX WARN: Removed duplicated region for block: B:59:0x0211  */
                            /* JADX WARN: Removed duplicated region for block: B:60:0x01a3  */
                            /* JADX WARN: Removed duplicated region for block: B:61:0x0184  */
                            /* JADX WARN: Removed duplicated region for block: B:62:0x017d  */
                            /* JADX WARN: Removed duplicated region for block: B:63:0x0162  */
                            /* JADX WARN: Removed duplicated region for block: B:64:0x015c  */
                            /* JADX WARN: Removed duplicated region for block: B:65:0x0151  */
                            /* JADX WARN: Removed duplicated region for block: B:66:0x0102  */
                            /* JADX WARN: Type inference failed for: r8v7 */
                            /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.String, nvb, td] */
                            /* JADX WARN: Type inference failed for: r8v9 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void m(e eVar, AtomicBoolean atomicBoolean, TLRPC.User user, Runnable runnable) {
                                ni2[] ni2VarArr;
                                ni2 ni2Var;
                                ?? r8;
                                if (eVar == null) {
                                    return;
                                }
                                Context context = eVar.getContext();
                                ni2[] ni2VarArr2 = new ni2[1];
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                rj rjVar = new rj(context, null);
                                yt7.i(rjVar);
                                qwb.X(rjVar, svb.j5, null);
                                qwb.G(rjVar, svb.Xc, null);
                                rjVar.setTextSize(1, 16.0f);
                                rjVar.setGravity((fg6.a0 ? 5 : 3) | 48);
                                sj sjVar = new sj(context, ni2VarArr2);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.H = (byte) 6;
                                alertDialog$Builder.n(sjVar);
                                uc0 uc0Var = new uc0((nvb) null);
                                uc0Var.s(ul.M(18.0f));
                                gf0 gf0Var = new gf0(context);
                                gf0Var.setRoundRadius(ul.M(20.0f));
                                sjVar.addView(gf0Var, n0f.d(40, 40.0f, (fg6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                tta ttaVar = new tta(context);
                                qwb.W(ttaVar, svb.E8, null);
                                ttaVar.setTextSize(20);
                                ttaVar.setTypeface(ul.o());
                                ttaVar.setGravity((fg6.a0 ? 5 : 3) | 16);
                                ttaVar.setEllipsizeByGradient(true);
                                ttaVar.l(user.first_name, false);
                                if (user.scam) {
                                    ttaVar.i(svb.f1);
                                } else if (user.fake) {
                                    ttaVar.i(svb.g1);
                                } else if (user.verified) {
                                    Drawable e = f10.e(context, R.drawable.verified_area);
                                    int i = svb.z9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    qwb.x(ttaVar, e, i, null, mode);
                                    Drawable e2 = f10.e(context, R.drawable.verified_check);
                                    ni2VarArr = ni2VarArr2;
                                    qwb.x(ttaVar, e2, svb.A9, null, mode);
                                    ttaVar.i(new uo2(e, e2));
                                    TextView textView = new TextView(context);
                                    qwb.X(textView, svb.m5, null);
                                    byte b = 1;
                                    er8.w(textView, 1, 14.0f, 1, 1);
                                    textView.setSingleLine(true);
                                    textView.setGravity((!fg6.a0 ? 5 : 3) | 16);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setOnClickListener(new ge(user, eVar, alertDialog$Builder, b));
                                    SpannableString valueOf = SpannableString.valueOf(fg6.M0(2131748079, null).concat("  "));
                                    ro2 ro2Var = new ro2(R.drawable.attach_arrow_right, 0);
                                    ro2Var.n = 1;
                                    ro2Var.c(ul.M(10.0f));
                                    valueOf.setSpan(ro2Var, valueOf.length() - 1, valueOf.length(), 33);
                                    textView.setText(valueOf);
                                    boolean z = fg6.a0;
                                    sjVar.addView(ttaVar, n0f.d(-1, -2.0f, (!z ? 5 : 3) | 48, !z ? 21 : 76, 0.0f, !z ? 76 : 21, 0.0f));
                                    boolean z2 = fg6.a0;
                                    sjVar.addView(textView, n0f.d(-1, -2.0f, (!z2 ? 5 : 3) | 48, !z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                    sjVar.addView(rjVar, n0f.d(-2, -2.0f, (!fg6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                    atomicBoolean.set(true);
                                    ni2Var = new ni2(1, eVar.getResourceProvider(), context);
                                    ni2VarArr[0] = ni2Var;
                                    if (!ni2Var.I) {
                                        ag1 ag1Var = ni2Var.c;
                                        ag1Var.setLines(3);
                                        ag1Var.setMaxLines(3);
                                        ag1Var.setSingleLine(false);
                                    }
                                    ni2VarArr[0].setBackgroundDrawable(svb.M0(false));
                                    ni2VarArr[0].e(ul.U2(fg6.a0(null, null, 2131747455, ijc.r(user))), "", true, false, false);
                                    ni2VarArr[0].setPadding(!fg6.a0 ? ul.M(16.0f) : ul.M(8.0f), 0, !fg6.a0 ? ul.M(8.0f) : ul.M(16.0f), 0);
                                    ni2VarArr[0].c(true, false);
                                    sjVar.addView(ni2VarArr[0], n0f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                    ni2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 8));
                                    if (ijc.B(user)) {
                                        r8 = 0;
                                        uc0Var.p = 1.0f;
                                        eVar.getCurrentAccount();
                                        uc0Var.q(user);
                                        gf0Var.g(user, uc0Var);
                                    } else {
                                        uc0Var.p = 0.8f;
                                        uc0Var.f(12);
                                        r8 = 0;
                                        gf0Var.n(null, null, uc0Var, user);
                                    }
                                    alertDialog$Builder.j(fg6.M0(2131744514, r8), new he(runnable, (byte) 2));
                                    alertDialog$Builder.g(fg6.M0(2131752563, r8), r8);
                                    eVar.showDialog(wdVar);
                                    rjVar.setText(ul.P2(fg6.M0(2131752870, r8), -1, 0, new je(wdVar, context, (byte) 1), r8));
                                }
                                ni2VarArr = ni2VarArr2;
                                TextView textView2 = new TextView(context);
                                qwb.X(textView2, svb.m5, null);
                                byte b2 = 1;
                                er8.w(textView2, 1, 14.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setGravity((!fg6.a0 ? 5 : 3) | 16);
                                textView2.setEllipsize(TextUtils.TruncateAt.END);
                                textView2.setOnClickListener(new ge(user, eVar, alertDialog$Builder, b2));
                                SpannableString valueOf2 = SpannableString.valueOf(fg6.M0(2131748079, null).concat("  "));
                                ro2 ro2Var2 = new ro2(R.drawable.attach_arrow_right, 0);
                                ro2Var2.n = 1;
                                ro2Var2.c(ul.M(10.0f));
                                valueOf2.setSpan(ro2Var2, valueOf2.length() - 1, valueOf2.length(), 33);
                                textView2.setText(valueOf2);
                                boolean z3 = fg6.a0;
                                sjVar.addView(ttaVar, n0f.d(-1, -2.0f, (!z3 ? 5 : 3) | 48, !z3 ? 21 : 76, 0.0f, !z3 ? 76 : 21, 0.0f));
                                boolean z22 = fg6.a0;
                                sjVar.addView(textView2, n0f.d(-1, -2.0f, (!z22 ? 5 : 3) | 48, !z22 ? 21 : 76, 24.0f, z22 ? 76 : 21, 0.0f));
                                sjVar.addView(rjVar, n0f.d(-2, -2.0f, (!fg6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                atomicBoolean.set(true);
                                ni2Var = new ni2(1, eVar.getResourceProvider(), context);
                                ni2VarArr[0] = ni2Var;
                                if (!ni2Var.I) {
                                }
                                ni2VarArr[0].setBackgroundDrawable(svb.M0(false));
                                ni2VarArr[0].e(ul.U2(fg6.a0(null, null, 2131747455, ijc.r(user))), "", true, false, false);
                                ni2VarArr[0].setPadding(!fg6.a0 ? ul.M(16.0f) : ul.M(8.0f), 0, !fg6.a0 ? ul.M(8.0f) : ul.M(16.0f), 0);
                                ni2VarArr[0].c(true, false);
                                sjVar.addView(ni2VarArr[0], n0f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                ni2VarArr[0].setOnClickListener(new k1(atomicBoolean, (byte) 8));
                                if (ijc.B(user)) {
                                }
                                alertDialog$Builder.j(fg6.M0(2131744514, r8), new he(runnable, (byte) 2));
                                alertDialog$Builder.g(fg6.M0(2131752563, r8), r8);
                                eVar.showDialog(wdVar);
                                rjVar.setText(ul.P2(fg6.M0(2131752870, r8), -1, 0, new je(wdVar, context, (byte) 1), r8));
                            }

                            public static void m0(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, long j, p11 p11Var, TLRPC.WebPage webPage, nvb nvbVar) {
                                if (ul.E1(context)) {
                                    String scheme = str == null ? null : Uri.parse(str).getScheme();
                                    if (q11.h(str) || !z3 || "mailto".equalsIgnoreCase(scheme)) {
                                        q11.t(context, Uri.parse(str), j == 0, z2, z4 && Uri.parse(str).getPath().matches("^/\\w*/[^\\d]*(?:\\?startapp=.*?|)$"), p11Var, null, false, true, false, false);
                                        return;
                                    }
                                    String d = q11.d(str, z);
                                    mg2 mg2Var = new mg2(context, str, j, z2, p11Var);
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
                                    String M0 = fg6.M0(2131747454, null);
                                    wd wdVar = alertDialog$Builder.a;
                                    wdVar.S = M0;
                                    TextView textView = new TextView(context);
                                    textView.setText(d);
                                    textView.setTextSize(1, 14.0f);
                                    int i = svb.j5;
                                    qwb.X(textView, i, nvbVar);
                                    textView.setGravity(17);
                                    textView.setMaxLines(5);
                                    textView.setEllipsize(TextUtils.TruncateAt.END);
                                    textView.setPadding(ul.M(14.0f), ul.M(12.0f), ul.M(14.0f), ul.M(12.0f));
                                    ShapeDrawable b0 = svb.b0(ul.M(22.0f), svb.r1(0.06f, svb.w0(i, nvbVar)));
                                    mwb K = qwb.K(0.06f, i);
                                    textView.setBackground(b0);
                                    qwb.j(textView, b0, K, null, nvbVar);
                                    LinearLayout j2 = to9.j(context, 1);
                                    j2.addView(textView, n0f.k(22.0f, 4.0f, 22.0f, 9.0f, -1, -2));
                                    int i2 = m6d.f;
                                    if (webPage != null && (webPage.site_name != null || webPage.title != null || webPage.description != null || webPage.photo != null || webPage.document != null)) {
                                        m6d m6dVar = new m6d(context, nvbVar);
                                        m6dVar.setWebPage(webPage);
                                        j2.addView(m6dVar, n0f.k(22.0f, 3.0f, 22.0f, 7.0f, -1, -2));
                                    }
                                    alertDialog$Builder.n(j2);
                                    wdVar.a = Math.min(ul.M(320.0f), (ul.q.x * 85) / 100);
                                    alertDialog$Builder.j(fg6.M0(2131747492, null), new m0(mg2Var, (byte) 15));
                                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                    alertDialog$Builder.o();
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r5v17 */
                            /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.String, nvb, td] */
                            /* JADX WARN: Type inference failed for: r5v21 */
                            public static void n(e eVar, TLRPC.User user, Runnable runnable, Runnable runnable2) {
                                ?? r5;
                                Context context = eVar.getContext();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                nj njVar = new nj(context, null);
                                yt7.i(njVar);
                                qwb.X(njVar, svb.j5, null);
                                qwb.G(njVar, svb.Xc, null);
                                njVar.setTextSize(1, 16.0f);
                                njVar.setGravity((fg6.a0 ? 5 : 3) | 48);
                                FrameLayout frameLayout = new FrameLayout(context);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.H = (byte) 6;
                                alertDialog$Builder.n(frameLayout);
                                uc0 uc0Var = new uc0((nvb) null);
                                uc0Var.s(ul.M(18.0f));
                                gf0 gf0Var = new gf0(context);
                                gf0Var.setRoundRadius(ul.M(20.0f));
                                frameLayout.addView(gf0Var, n0f.d(40, 40.0f, (fg6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                tta ttaVar = new tta(context);
                                qwb.W(ttaVar, svb.E8, null);
                                ttaVar.setTextSize(20);
                                ttaVar.setTypeface(ul.o());
                                ttaVar.setGravity((fg6.a0 ? 5 : 3) | 16);
                                ttaVar.setEllipsizeByGradient(true);
                                ttaVar.l(user.first_name, false);
                                if (user.scam) {
                                    ttaVar.i(svb.f1);
                                } else if (user.fake) {
                                    ttaVar.i(svb.g1);
                                } else if (user.verified) {
                                    Drawable e = f10.e(context, R.drawable.verified_area);
                                    int i = svb.z9;
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    qwb.x(ttaVar, e, i, null, mode);
                                    Drawable e2 = f10.e(context, R.drawable.verified_check);
                                    qwb.x(ttaVar, e2, svb.A9, null, mode);
                                    ttaVar.i(new uo2(e, e2));
                                }
                                TextView textView = new TextView(context);
                                qwb.X(textView, svb.m5, null);
                                er8.w(textView, 1, 14.0f, 1, 1);
                                textView.setSingleLine(true);
                                textView.setGravity((fg6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setOnClickListener(new ge(user, eVar, alertDialog$Builder, (byte) 0));
                                SpannableString valueOf = SpannableString.valueOf(fg6.M0(2131748079, null).concat("  "));
                                ro2 ro2Var = new ro2(R.drawable.attach_arrow_right, 0);
                                ro2Var.n = 1;
                                ro2Var.c(ul.M(10.0f));
                                valueOf.setSpan(ro2Var, valueOf.length() - 1, valueOf.length(), 33);
                                textView.setText(valueOf);
                                boolean z = fg6.a0;
                                frameLayout.addView(ttaVar, n0f.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 76, 0.0f, z ? 76 : 21, 0.0f));
                                boolean z2 = fg6.a0;
                                frameLayout.addView(textView, n0f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 24.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(njVar, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 1.0f));
                                if (ijc.B(user)) {
                                    uc0Var.p = 0.8f;
                                    uc0Var.f(12);
                                    r5 = 0;
                                    gf0Var.n(null, null, uc0Var, user);
                                } else {
                                    r5 = 0;
                                    uc0Var.p = 1.0f;
                                    eVar.getCurrentAccount();
                                    uc0Var.q(user);
                                    gf0Var.g(user, uc0Var);
                                }
                                byte b = 0;
                                alertDialog$Builder.j(fg6.M0(2131744514, r5), new he(runnable, b));
                                alertDialog$Builder.g(fg6.M0(2131752563, r5), r5);
                                eVar.showDialog(wdVar, false, new ie(runnable2, b));
                                njVar.setText(ul.P2(fg6.M0(2131752870, r5), -1, 0, new je(wdVar, context, b), r5));
                            }

                            public static void n0(e eVar, String str, boolean z, boolean z2) {
                                o0(eVar, str, z, true, z2, false, null, null, null);
                            }

                            public static in6 o(Activity activity, zj7 zj7Var, nvb nvbVar) {
                                if (activity == null) {
                                    return null;
                                }
                                in6 in6Var = new in6(activity, nvbVar);
                                ((qy0) in6Var.a).u0 = false;
                                ww7 ww7Var = new ww7(activity, nvbVar);
                                ww7Var.setTextOffset(ul.M(10.0f));
                                ww7Var.setItemCount(5);
                                ww7 ww7Var2 = new ww7(activity, nvbVar);
                                ww7Var2.setItemCount(5);
                                ww7Var2.setTextOffset(-ul.M(10.0f));
                                ww7 ww7Var3 = new ww7(activity, nvbVar);
                                ww7Var3.setItemCount(5);
                                ww7Var3.setTextOffset(-ul.M(24.0f));
                                oi oiVar = new oi(activity, ww7Var, ww7Var2, ww7Var3, (byte) 6);
                                oiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(activity);
                                oiVar.addView(frameLayout, n0f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(activity);
                                textView.setText(fg6.M0(2131752090, null));
                                xg4.w(textView, svb.j5, nvbVar, 1, 20.0f);
                                frameLayout.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new r8((byte) 10));
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                oiVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                System.currentTimeMillis();
                                zb zbVar = new zb(activity, (byte) 7);
                                linearLayout.addView(ww7Var, n0f.l(0.25f, 0, yt7.s4));
                                ww7Var.setMinValue(1);
                                ww7Var.setMaxValue(31);
                                ww7Var.setWrapSelectorWheel(false);
                                ww7Var.setFormatter(new pg((byte) 11));
                                fg fgVar = new fg(ww7Var, ww7Var2, ww7Var3, (byte) 2);
                                ww7Var.setOnValueChangedListener(fgVar);
                                ww7Var2.setMinValue(0);
                                ww7Var2.setMaxValue(11);
                                ww7Var2.setWrapSelectorWheel(false);
                                linearLayout.addView(ww7Var2, n0f.l(0.5f, 0, yt7.s4));
                                ww7Var2.setFormatter(new pg((byte) 12));
                                ww7Var2.setOnValueChangedListener(fgVar);
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(1375315200000L);
                                int i = calendar.get(1);
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i2 = calendar.get(1);
                                ww7Var3.setMinValue(i);
                                ww7Var3.setMaxValue(i2);
                                ww7Var3.setWrapSelectorWheel(false);
                                ww7Var3.setFormatter(new pg((byte) 13));
                                linearLayout.addView(ww7Var3, n0f.l(0.25f, 0, yt7.s4));
                                ww7Var3.setOnValueChangedListener(fgVar);
                                ww7Var.setValue(31);
                                ww7Var2.setValue(12);
                                ww7Var3.setValue(i2);
                                b(ww7Var, ww7Var2, ww7Var3);
                                zbVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                                zbVar.setGravity(17);
                                qwb.X(zbVar, svb.Hi, nvbVar);
                                zbVar.setTextSize(1, 14.0f);
                                zbVar.setTypeface(ul.o());
                                zbVar.setText(fg6.M0(2131748812, null));
                                int M = ul.M(8.0f);
                                int i3 = svb.Di;
                                int w0 = svb.w0(i3, nvbVar);
                                int i4 = svb.Fi;
                                int w02 = svb.w0(i4, nvbVar);
                                kg0 i0 = svb.i0(M, M, M, M, w0, w02, w02);
                                mwb M2 = qwb.M(i3);
                                mwb M3 = qwb.M(i4);
                                zbVar.setBackground(i0);
                                qwb.j(zbVar, i0, M2, M3, nvbVar);
                                oiVar.addView(zbVar, n0f.t(-1, 48, 83, 16, 15, 16, 16));
                                zbVar.setOnClickListener(new lg(ww7Var, ww7Var2, ww7Var3, calendar, zj7Var, in6Var, (byte) 2));
                                ((qy0) in6Var.a).N = oiVar;
                                return in6Var;
                            }

                            public static void o0(e eVar, String str, boolean z, boolean z2, boolean z3, boolean z4, p11 p11Var, TLRPC.WebPage webPage, nvb nvbVar) {
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                m0(eVar.getParentActivity(), str, z, z2, z3, z4, eVar instanceof gw1 ? ((gw1) eVar).y8 : 0L, p11Var, webPage, nvbVar);
                            }

                            public static void p(e eVar, TLRPC.User user, boolean z) {
                                String M0;
                                String a0;
                                if (eVar.getParentActivity() == null || user == null || ijc.z(user) || uic.h(eVar.getCurrentAccount()).e() == user.id) {
                                    return;
                                }
                                eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                FrameLayout frameLayout = new FrameLayout(parentActivity);
                                byte b = 0;
                                if (z) {
                                    M0 = fg6.M0(2131743206, null);
                                    a0 = fg6.a0("VideoCallAlert", null, 2131743207, ijc.r(user));
                                } else {
                                    M0 = fg6.M0(2131752605, null);
                                    a0 = fg6.a0("CallAlert", null, 2131752606, ijc.r(user));
                                }
                                ji jiVar = new ji(parentActivity);
                                yt7.i(jiVar);
                                qwb.X(jiVar, svb.j5, null);
                                jiVar.setTextSize(1, 16.0f);
                                jiVar.setGravity((fg6.a0 ? 5 : 3) | 48);
                                jiVar.setText(ul.U2(a0));
                                uc0 uc0Var = new uc0((nvb) null);
                                uc0Var.s(ul.M(12.0f));
                                uc0Var.p = 1.0f;
                                eVar.getCurrentAccount();
                                uc0Var.q(user);
                                gf0 gf0Var = new gf0(parentActivity);
                                gf0Var.setRoundRadius(ul.M(20.0f));
                                gf0Var.g(user, uc0Var);
                                frameLayout.addView(gf0Var, n0f.d(40, 40.0f, (fg6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                TextView textView = new TextView(parentActivity);
                                xg4.w(textView, svb.E8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((fg6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                textView.setText(M0);
                                boolean z2 = fg6.a0;
                                frameLayout.addView(textView, n0f.d(-1, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 76, 11.0f, z2 ? 76 : 21, 0.0f));
                                frameLayout.addView(jiVar, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 48, 24.0f, 57.0f, 24.0f, 9.0f));
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(parentActivity);
                                alertDialog$Builder.n(frameLayout);
                                alertDialog$Builder.j(fg6.M0(2131752608, null), new ph(eVar, user, z, b));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                eVar.showDialog(alertDialog$Builder.a);
                            }

                            public static void p0(Activity activity, int i, Runnable runnable, boolean z, nvb nvbVar) {
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                int i2 = qh7.s1(i).i3;
                                if ((i2 & 1) != 0) {
                                    f10.s(null, 2131748430, arrayList, 0, arrayList2);
                                }
                                if ((i2 & 2) != 0) {
                                    f10.s(null, 2131748432, arrayList, 1, arrayList2);
                                }
                                if ((i2 & 4) != 0) {
                                    f10.s(null, 2131748428, arrayList, 3, arrayList2);
                                }
                                arrayList.add(fg6.M0(2131748431, null));
                                byte b = 2;
                                arrayList2.add(2);
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, activity);
                                alertDialog$Builder.a.S = fg6.M0(2131748429, null);
                                LinearLayout linearLayout = new LinearLayout(activity);
                                linearLayout.setOrientation(1);
                                alertDialog$Builder.n(linearLayout);
                                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                    l99 l99Var = new l99(activity, nvbVar);
                                    l99Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
                                    l99Var.setTag(Integer.valueOf(i3));
                                    a(l99Var, svb.g7, svb.E5, null);
                                    l99Var.b((CharSequence) arrayList.get(i3), fma.k0 == ((Integer) arrayList2.get(i3)).intValue());
                                    int i4 = svb.i6;
                                    kg0 f0 = svb.f0(svb.x0(null, i4, false), 2, -1);
                                    mwb M = qwb.M(i4);
                                    l99Var.setBackground(f0);
                                    qwb.j(l99Var, f0, null, M, null);
                                    linearLayout.addView(l99Var);
                                    l99Var.setOnClickListener(new c0(arrayList2, runnable, alertDialog$Builder, b));
                                }
                                if (!z) {
                                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                }
                                wd o = alertDialog$Builder.o();
                                if (z) {
                                    o.setCanceledOnTouchOutside(false);
                                }
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:39:0x0180, code lost:
                            
                                if (se2.p0(r35) == false) goto L60;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:40:0x0198, code lost:
                            
                                r8 = new ni2(1, r38, r6);
                                r11[0] = r8;
                                r8.setBackgroundDrawable(svb.M0(false));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:41:0x01a8, code lost:
                            
                                if (r35 == null) goto L63;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:42:0x01aa, code lost:
                            
                                r11[0].e(fg6.M0(2131751482, null), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:43:0x01dd, code lost:
                            
                                r2 = r11[0];
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:44:0x01e3, code lost:
                            
                                if (fg6.a0 == false) goto L67;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:45:0x01e5, code lost:
                            
                                r4 = ul.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:47:0x01f0, code lost:
                            
                                if (fg6.a0 == false) goto L72;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:48:0x01f2, code lost:
                            
                                r5 = ul.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:50:0x01fd, code lost:
                            
                                r2.setPadding(r4, 0, r5, 0);
                                r15.addView(r11[0], n0f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                r11[0].c(false, false);
                                r11[0].setOnClickListener(new re(r1, 2));
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:64:0x01f8, code lost:
                            
                                r5 = ul.M(16.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:65:0x01ea, code lost:
                            
                                r4 = ul.M(8.0f);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:66:0x01bf, code lost:
                            
                                r11[0].e(fg6.a0("DeleteMessagesOptionAlso", null, 2131751483, ijc.k(r34, true)), "", false, false, false);
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:74:0x0196, code lost:
                            
                                if (se2.p0(r35) == false) goto L60;
                             */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void q(e eVar, int i, TLRPC.User user, TLRPC.Chat chat, boolean z, xj7 xj7Var, nvb nvbVar) {
                                boolean z2;
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                if (user == null && chat == null) {
                                    return;
                                }
                                int currentAccount = eVar.getCurrentAccount();
                                Activity parentActivity = eVar.getParentActivity();
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, parentActivity);
                                long e = uic.h(currentAccount).e();
                                ni2[] ni2VarArr = new ni2[1];
                                hi hiVar = new hi(parentActivity);
                                yt7.i(hiVar);
                                qwb.X(hiVar, svb.j5, null);
                                hiVar.setTextSize(1, 16.0f);
                                hiVar.setGravity((fg6.a0 ? 5 : 3) | 48);
                                ii iiVar = new ii(parentActivity, ni2VarArr);
                                alertDialog$Builder.n(iiVar);
                                TextView textView = new TextView(parentActivity);
                                xg4.w(textView, svb.E8, null, 1, 20.0f);
                                textView.setLines(1);
                                textView.setMaxLines(1);
                                textView.setSingleLine(true);
                                textView.setGravity((fg6.a0 ? 5 : 3) | 16);
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                                iiVar.addView(textView, n0f.d(-1, -2.0f, (fg6.a0 ? 5 : 3) | 48, 24.0f, 11.0f, 24.0f, 0.0f));
                                iiVar.addView(hiVar, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 48, 24.0f, 48.0f, 24.0f, 18.0f));
                                if (i == -1) {
                                    textView.setText(fg6.a0("ClearHistory", null, 2131752047, new Object[0]));
                                    if (user != null) {
                                        hiVar.setText(ul.U2(fg6.a0("AreYouSureClearHistoryWithUser", null, 2131754092, ijc.r(user))));
                                    } else if (z) {
                                        if (se2.V(chat)) {
                                            hiVar.setText(ul.U2(fg6.a0("AreYouSureClearHistoryWithChannel", null, 2131754095, chat.title)));
                                            z2 = false;
                                        } else {
                                            hiVar.setText(ul.U2(fg6.a0("AreYouSureClearHistoryWithChat", null, 2131754094, chat.title)));
                                        }
                                    } else if (chat.megagroup) {
                                        hiVar.setText(fg6.M0(2131754097, null));
                                    } else {
                                        hiVar.setText(fg6.M0(2131754099, null));
                                    }
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    textView.setText(fg6.G(i, "DeleteDays", new Object[0]));
                                    hiVar.setText(fg6.M0(2131751493, null));
                                }
                                boolean[] zArr = new boolean[1];
                                zArr[z2 ? 1 : 0] = z2;
                                if (chat != null && z && se2.t0(chat)) {
                                    zArr[z2 ? 1 : 0] = true;
                                }
                                if (user != null) {
                                    long j = user.id;
                                    if (j != e) {
                                        if (j != 489000) {
                                        }
                                    }
                                }
                                if (chat != null) {
                                    if (z) {
                                        if (!se2.t0(chat)) {
                                            if (!se2.V(chat)) {
                                            }
                                        }
                                    }
                                }
                                CharSequence M0 = fg6.M0(2131751556, null);
                                if (chat != null && z && se2.t0(chat) && !se2.V(chat)) {
                                    M0 = fg6.M0(2131752049, null);
                                }
                                alertDialog$Builder.j(M0, new o(xj7Var, zArr, (byte) 10));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                wd wdVar = alertDialog$Builder.a;
                                eVar.showDialog(wdVar);
                                TextView textView2 = (TextView) wdVar.f(-1);
                                if (textView2 != null) {
                                    qwb.X(textView2, svb.q7, null);
                                }
                            }

                            public static void q0(int i, nvb nvbVar, e eVar) {
                                if (i == 0 || eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, eVar.getParentActivity());
                                String M0 = fg6.M0(2131743513, null);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = M0;
                                if (i == 1) {
                                    wdVar.U = fg6.M0(2131751045, null);
                                } else if (i == 2) {
                                    wdVar.U = fg6.M0(2131751057, null);
                                } else if (i == 3) {
                                    wdVar.U = fg6.M0(2131751051, null);
                                } else if (i == 4) {
                                    wdVar.U = fg6.M0(2131751044, null);
                                } else if (i == 5) {
                                    wdVar.U = fg6.M0(2131751056, null);
                                } else if (i == 6) {
                                    wdVar.U = fg6.M0(2131751050, null);
                                } else if (i == 7) {
                                    wdVar.U = fg6.M0(2131751048, null);
                                } else if (i == 8) {
                                    wdVar.U = fg6.M0(2131751049, null);
                                } else if (i == 9) {
                                    wdVar.U = fg6.M0(2131751040, null);
                                } else if (i == 10) {
                                    wdVar.U = fg6.M0(2131751052, null);
                                } else if (i == 11) {
                                    wdVar.U = fg6.M0(2131751041, null);
                                } else if (i == 12) {
                                    wdVar.U = fg6.M0(2131751053, null);
                                } else if (i == 13) {
                                    wdVar.U = fg6.M0(2131751038, null);
                                } else if (i == 14) {
                                    wdVar.U = fg6.M0(2131751039, null);
                                } else if (i == 15) {
                                    wdVar.U = fg6.M0(2131751046, null);
                                } else if (i == 16) {
                                    wdVar.U = fg6.M0(2131751047, null);
                                } else if (i == 17) {
                                    wdVar.U = fg6.M0(2131751058, null);
                                } else if (i == 18) {
                                    wdVar.U = fg6.M0(2131751059, null);
                                } else if (i == 19) {
                                    wdVar.U = fg6.M0(2131751054, null);
                                } else if (i == 20) {
                                    wdVar.U = fg6.M0(2131751055, null);
                                } else if (i == 21) {
                                    wdVar.U = fg6.M0(2131751042, null);
                                } else if (i == 22) {
                                    wdVar.U = fg6.M0(2131751043, null);
                                }
                                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                eVar.showDialog(wdVar, true, null);
                            }

                            public static void r(e eVar, boolean z, TLRPC.Chat chat, TLRPC.User user, boolean z2, boolean z3, boolean z4, boolean z5, xj7 xj7Var) {
                                s(eVar, z, false, chat, user, z2, z3, z4, z5, xj7Var, eVar != null ? eVar.getResourceProvider() : null);
                            }

                            public static wd r0(e eVar, String str, String str2, nvb nvbVar) {
                                if (eVar == null) {
                                    eVar = LaunchActivity.S();
                                }
                                if (str2 == null || eVar == null || eVar.getParentActivity() == null) {
                                    return null;
                                }
                                wd wdVar = L(eVar.getParentActivity(), str, str2, null, null, nvbVar).a;
                                eVar.showDialog(wdVar);
                                return wdVar;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:101:0x069e  */
                            /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:104:0x0609  */
                            /* JADX WARN: Removed duplicated region for block: B:133:0x0486  */
                            /* JADX WARN: Removed duplicated region for block: B:184:0x042a  */
                            /* JADX WARN: Removed duplicated region for block: B:205:0x030e  */
                            /* JADX WARN: Removed duplicated region for block: B:213:0x038f  */
                            /* JADX WARN: Removed duplicated region for block: B:216:0x03a0  */
                            /* JADX WARN: Removed duplicated region for block: B:220:0x03e2  */
                            /* JADX WARN: Removed duplicated region for block: B:222:0x03a9  */
                            /* JADX WARN: Removed duplicated region for block: B:223:0x0394  */
                            /* JADX WARN: Removed duplicated region for block: B:225:0x0345  */
                            /* JADX WARN: Removed duplicated region for block: B:236:0x03ef  */
                            /* JADX WARN: Removed duplicated region for block: B:90:0x03f4  */
                            /* JADX WARN: Removed duplicated region for block: B:94:0x0441  */
                            /* JADX WARN: Removed duplicated region for block: B:98:0x0601  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void s(final e eVar, final boolean z, final boolean z2, final TLRPC.Chat chat, final TLRPC.User user, final boolean z3, final boolean z4, boolean z5, final boolean z6, final xj7 xj7Var, final nvb nvbVar) {
                                long j;
                                boolean z7;
                                uc0 uc0Var;
                                TLRPC.Chat chat2;
                                ni2[] ni2VarArr;
                                di diVar;
                                ArrayList arrayList;
                                wd wdVar;
                                uc0 uc0Var2;
                                float f;
                                float f2;
                                boolean z8;
                                uc0 uc0Var3;
                                boolean z9;
                                boolean z10;
                                String str;
                                CharSequence M0;
                                TextView textView;
                                if (eVar == null || eVar.getParentActivity() == null) {
                                    return;
                                }
                                if (chat == null && user == null) {
                                    return;
                                }
                                final int currentAccount = eVar.getCurrentAccount();
                                final Activity parentActivity = eVar.getParentActivity();
                                final AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, parentActivity);
                                long e = uic.h(currentAccount).e();
                                ni2[] ni2VarArr2 = new ni2[1];
                                di diVar2 = new di(parentActivity);
                                yt7.i(diVar2);
                                qwb.X(diVar2, svb.j5, null);
                                diVar2.setTextSize(1, 16.0f);
                                diVar2.setGravity((fg6.a0 ? 5 : 3) | 48);
                                if (!z6 && se2.T(chat) && se2.t0(chat)) {
                                    j = e;
                                    z7 = true;
                                } else {
                                    j = e;
                                    z7 = false;
                                }
                                ei eiVar = new ei(parentActivity, ni2VarArr2);
                                wd wdVar2 = alertDialog$Builder.a;
                                wdVar2.H = (byte) 6;
                                alertDialog$Builder.n(eiVar);
                                uc0 uc0Var4 = new uc0((nvb) null);
                                uc0Var4.s(ul.M(18.0f));
                                gf0 gf0Var = new gf0(parentActivity);
                                gf0Var.setRoundRadius(ul.M(15.0f));
                                eiVar.addView(gf0Var, n0f.d(30, 30.0f, (fg6.a0 ? 5 : 3) | 48, 22.0f, 5.0f, 22.0f, 0.0f));
                                ao aoVar = new ao(parentActivity, false, false, false);
                                qwb.U(aoVar, svb.E8, null);
                                aoVar.setTextSize(ul.M(20.0f));
                                aoVar.setTypeface(ul.o());
                                aoVar.setGravity((fg6.a0 ? 5 : 3) | 16);
                                aoVar.setEllipsizeByGradient(true);
                                final boolean z11 = z7;
                                if (z) {
                                    if (z7) {
                                        aoVar.setText(fg6.M0(2131752046, null));
                                    } else {
                                        aoVar.setText(fg6.M0(2131752047, null));
                                    }
                                } else if (chat == null) {
                                    aoVar.setText(fg6.M0(2131751511, null));
                                } else if (se2.Y(chat)) {
                                    aoVar.setText(fg6.M0(2131751892, null));
                                } else if (!se2.T(chat)) {
                                    aoVar.setText(fg6.M0(2131748735, null));
                                } else if (chat.monoforum) {
                                    aoVar.setText(fg6.M0(2131748739, null));
                                } else if (chat.megagroup) {
                                    aoVar.setText(fg6.M0(2131748735, null));
                                } else {
                                    aoVar.setText(fg6.M0(2131748748, null));
                                }
                                boolean z12 = fg6.a0;
                                eiVar.addView(aoVar, n0f.d(-1, 24.0f, (z12 ? 5 : 3) | 48, z12 ? 22 : 65, 7.66f, z12 ? 65 : 22, 0.0f));
                                eiVar.addView(diVar2, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 48, 24.0f, 49.0f, 24.0f, 1.0f));
                                if (se2.p0(chat)) {
                                    uc0Var = uc0Var4;
                                    chat2 = eVar.getMessagesController().u1(chat.id);
                                } else {
                                    uc0Var = uc0Var4;
                                    chat2 = null;
                                }
                                boolean z13 = !z3 && user != null && (user != null && !user.bot && (user.id > j ? 1 : (user.id == j ? 0 : -1)) != 0 && qh7.s1(currentAccount).X2) && (user != null ? qh7.s1(currentAccount).W2 : qh7.s1(currentAccount).V2) == Integer.MAX_VALUE;
                                final boolean[] zArr = new boolean[1];
                                if (user != null) {
                                    ni2VarArr = ni2VarArr2;
                                    diVar = diVar2;
                                    arrayList = (ArrayList) qh7.s1(currentAccount).U.f(user.id);
                                } else {
                                    ni2VarArr = ni2VarArr2;
                                    diVar = diVar2;
                                    arrayList = null;
                                }
                                boolean z14 = (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((k97) arrayList.get(0)).k == null || (!(((k97) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionUserJoined) && !(((k97) arrayList.get(0)).k.action instanceof TLRPC.TL_messageActionContactSignUp))) ? false : true;
                                if (user != null) {
                                    f = 10.0f;
                                    if (user.bot) {
                                        uc0Var2 = uc0Var;
                                        f2 = 8.0f;
                                        if (user.id != 489000) {
                                            ni2 ni2Var = new ni2(1, nvbVar, parentActivity);
                                            ni2VarArr[0] = ni2Var;
                                            ni2Var.setBackground(svb.M0(false));
                                            ni2VarArr[0].e(fg6.M0(2131753679, null), "", false, false, false);
                                            wdVar = wdVar2;
                                            ni2VarArr[0].setPadding(fg6.a0 ? ul.M(16.0f) : ul.M(8.0f), ul.M(10.0f), fg6.a0 ? ul.M(8.0f) : ul.M(16.0f), ul.M(10.0f));
                                            ni2 ni2Var2 = ni2VarArr[0];
                                            zArr[0] = true;
                                            ni2Var2.c(true, false);
                                            ni2VarArr[0].setMultiline(true);
                                            eiVar.addView(ni2VarArr[0], n0f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                            ni2VarArr[0].setOnClickListener(new re(zArr, (byte) 1));
                                            uc0Var3 = uc0Var2;
                                            z9 = false;
                                            if (user == null) {
                                                uc0 uc0Var5 = uc0Var3;
                                                if (ijc.B(user)) {
                                                    uc0Var5.p = 0.6f;
                                                    uc0Var5.f(12);
                                                    gf0Var.n(null, null, uc0Var5, user);
                                                } else if (user.id == j) {
                                                    uc0Var5.p = 0.6f;
                                                    uc0Var5.f(1);
                                                    gf0Var.n(null, null, uc0Var5, user);
                                                } else {
                                                    uc0Var5.p = 1.0f;
                                                    eVar.getCurrentAccount();
                                                    uc0Var5.q(user);
                                                    gf0Var.g(user, uc0Var5);
                                                }
                                            } else {
                                                uc0 uc0Var6 = uc0Var3;
                                                eVar.getCurrentAccount();
                                                uc0Var6.p(chat2 != null ? chat2 : chat);
                                                gf0Var.g(chat2 != null ? chat2 : chat, uc0Var6);
                                            }
                                            if (z2) {
                                                di diVar3 = diVar;
                                                if (!z) {
                                                    str = null;
                                                    if (user != null) {
                                                        if (z3) {
                                                            diVar3.setText(ul.U2(fg6.a0(null, null, 2131754072, ijc.r(user))));
                                                        } else if (user.id == j) {
                                                            diVar3.setText(ul.U2(fg6.M0(2131754075, null)));
                                                            str = null;
                                                        } else if (!user.bot || user.support) {
                                                            str = null;
                                                            diVar3.setText(ul.U2(fg6.a0(null, null, 2131754071, ijc.r(user))));
                                                        } else {
                                                            str = null;
                                                            diVar3.setText(ul.U2(fg6.a0(null, null, 2131754073, ijc.r(user))));
                                                        }
                                                    } else if (se2.T(chat)) {
                                                        String a0 = chat2 != null ? fg6.a0(null, null, 2131748090, chat2.title) : chat.title;
                                                        if (chat.megagroup) {
                                                            diVar3.setText(ul.U2(fg6.a0(null, null, 2131748387, a0)));
                                                        } else {
                                                            diVar3.setText(ul.U2(fg6.a0(null, null, 2131752354, a0)));
                                                        }
                                                    } else {
                                                        diVar3.setText(ul.U2(fg6.a0(null, null, 2131754089, chat.title)));
                                                    }
                                                } else if (user == null) {
                                                    String a02 = chat2 != null ? fg6.a0(null, null, 2131748090, chat2.title) : chat.title;
                                                    if (!se2.T(chat) || (chat.megagroup && !se2.t0(chat))) {
                                                        str = null;
                                                        diVar3.setText(ul.U2(fg6.a0(null, null, 2131754094, a02)));
                                                    } else if (chat.megagroup) {
                                                        str = null;
                                                        diVar3.setText(fg6.M0(2131754097, null));
                                                    } else {
                                                        str = null;
                                                        diVar3.setText(fg6.M0(2131754099, null));
                                                    }
                                                } else if (z3) {
                                                    str = null;
                                                    diVar3.setText(ul.U2(fg6.a0(null, null, 2131754093, ijc.r(user))));
                                                } else {
                                                    str = null;
                                                    if (user.id == j) {
                                                        diVar3.setText(ul.U2(fg6.M0(2131754096, null)));
                                                    } else {
                                                        diVar3.setText(ul.U2(fg6.a0(null, null, 2131754092, ijc.r(user))));
                                                    }
                                                }
                                            } else if (ijc.D(user)) {
                                                str = null;
                                                diVar.setText(ul.U2(fg6.M0(2131751539, null)));
                                            } else {
                                                di diVar4 = diVar;
                                                str = null;
                                                if (chat == null || !se2.V(chat)) {
                                                    diVar4.setText(ul.U2(fg6.M0(2131751543, null)));
                                                    str = null;
                                                } else {
                                                    diVar4.setText(ul.U2(fg6.M0(2131751542, null)));
                                                }
                                            }
                                            if (!z2) {
                                                M0 = fg6.M0(2131751548, str);
                                            } else if (z) {
                                                M0 = z11 ? fg6.M0(2131752046, str) : fg6.M0(2131752048, str);
                                            } else if (z9 && zArr[0]) {
                                                M0 = fg6.M0(se2.V(chat) ? 2131752389 : 2131751488, str);
                                            } else {
                                                M0 = se2.T(chat) ? chat.monoforum ? fg6.M0(2131748739, str) : chat.megagroup ? fg6.M0(2131748734, str) : fg6.M0(2131748746, str) : fg6.M0(2131751511, str);
                                            }
                                            wd wdVar3 = wdVar;
                                            alertDialog$Builder.j(M0, new td() { // from class: ah
                                                @Override // td
                                                public final void r(wd wdVar4, int i) {
                                                    boolean z15 = z11;
                                                    final boolean z16 = z2;
                                                    final boolean[] zArr2 = zArr;
                                                    final xj7 xj7Var2 = xj7Var;
                                                    boolean z17 = true;
                                                    if (!z15 && !z16 && !z3) {
                                                        final TLRPC.User user2 = user;
                                                        boolean D = ijc.D(user2);
                                                        final e eVar2 = eVar;
                                                        final boolean z18 = z;
                                                        final TLRPC.Chat chat3 = chat;
                                                        final boolean z19 = z4;
                                                        final boolean z20 = z6;
                                                        final nvb nvbVar2 = nvbVar;
                                                        if (D) {
                                                            xj.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, xj7Var2, nvbVar2);
                                                            return;
                                                        }
                                                        if (user2 != null && zArr2[0]) {
                                                            gk7 a03 = gk7.a0(eVar2.getCurrentAccount());
                                                            a03.a.b(new gj7(a03, user2.id, new zj7() { // from class: te
                                                                @Override // zj7
                                                                public final void a(int i2) {
                                                                    boolean[] zArr3 = zArr2;
                                                                    xj7 xj7Var3 = xj7Var2;
                                                                    if (i2 < 50) {
                                                                        xj7Var3.i(zArr3[0]);
                                                                    } else {
                                                                        xj.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, xj7Var3, nvbVar2);
                                                                    }
                                                                }
                                                            }, (byte) 0));
                                                            return;
                                                        }
                                                        if (se2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                            final p11 j2 = alertDialog$Builder.a.j(-1, true, true);
                                                            j2.d();
                                                            TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                            tL_channels_getFutureCreatorAfterLeave.channel = qh7.i1(chat3);
                                                            final int i2 = currentAccount;
                                                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                            sc scVar = new sc((byte) 0);
                                                            final Activity activity = parentActivity;
                                                            connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, scVar, new fkc() { // from class: ue
                                                                @Override // fkc
                                                                public final void a(Object obj, Object obj2) {
                                                                    TLRPC.User user3 = (TLRPC.User) obj;
                                                                    p11.this.c(false);
                                                                    TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                    xj7 xj7Var3 = xj7Var2;
                                                                    if (user4 == null) {
                                                                        xj7Var3.i(z16 || zArr2[0]);
                                                                        return;
                                                                    }
                                                                    Activity activity2 = activity;
                                                                    TLRPC.Chat chat4 = chat3;
                                                                    hf hfVar = new hf(activity2, chat4, user4, i2, xj7Var3, nvbVar2, (byte) 0);
                                                                    jf jfVar = new jf(xj7Var3, (byte) 0);
                                                                    e eVar3 = eVar2;
                                                                    if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                        return;
                                                                    }
                                                                    Context context = eVar3.getContext();
                                                                    TLRPC.User f3 = uic.h(eVar3.getCurrentAccount()).f();
                                                                    boolean V = se2.V(chat4);
                                                                    FrameLayout frameLayout = new FrameLayout(context);
                                                                    frameLayout.setClipToPadding(false);
                                                                    frameLayout.setClipChildren(false);
                                                                    gf0 gf0Var2 = new gf0(context);
                                                                    uc0 uc0Var7 = new uc0((nvb) null);
                                                                    uc0Var7.q(f3);
                                                                    gf0Var2.setRoundRadius(ul.M(30.0f));
                                                                    gf0Var2.g(f3, uc0Var7);
                                                                    frameLayout.addView(gf0Var2, n0f.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                    ImageView imageView = new ImageView(context);
                                                                    imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                    qwb.s(imageView, svb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                    frameLayout.addView(imageView, n0f.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                    fi fiVar = new fi(context);
                                                                    uc0 uc0Var8 = new uc0((nvb) null);
                                                                    uc0Var8.q(user4);
                                                                    fiVar.setRoundRadius(ul.M(30.0f));
                                                                    fiVar.g(user4, uc0Var8);
                                                                    frameLayout.addView(fiVar, n0f.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                    gf0 gf0Var3 = new gf0(context);
                                                                    uc0 uc0Var9 = new uc0((nvb) null);
                                                                    uc0Var9.p(chat4);
                                                                    gf0Var3.setRoundRadius(ul.M(12.0f));
                                                                    gf0Var3.g(chat4, uc0Var9);
                                                                    frameLayout.addView(gf0Var3, n0f.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                    wd wdVar5 = alertDialog$Builder2.a;
                                                                    wdVar5.M0 = -1.0f;
                                                                    wdVar5.W = frameLayout;
                                                                    wdVar5.S = fg6.M0(V ? 2131748744 : 2131748736, null);
                                                                    wdVar5.U = ul.U2(fg6.a0(null, null, V ? 2131748745 : 2131748737, ijc.r(user4), chat4.title));
                                                                    alertDialog$Builder2.g(fg6.M0(2131754195, null), new m0(hfVar, (byte) 10));
                                                                    alertDialog$Builder2.h(fg6.M0(2131752563, null), null);
                                                                    alertDialog$Builder2.j(fg6.M0(V ? 2131748748 : 2131748734, null), new m0(jfVar, (byte) 11));
                                                                    wdVar5.show();
                                                                    View f4 = wdVar5.f(-1);
                                                                    if (f4 instanceof TextView) {
                                                                        qwb.X((TextView) f4, svb.q7, null);
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                        xj7Var2 = xj7Var2;
                                                    }
                                                    if (!z16 && !zArr2[0]) {
                                                        z17 = false;
                                                    }
                                                    xj7Var2.i(z17);
                                                }
                                            });
                                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                            eVar.showDialog(wdVar3);
                                            textView = (TextView) wdVar3.f(-1);
                                            if (textView == null) {
                                                qwb.X(textView, svb.q7, null);
                                                return;
                                            }
                                            return;
                                        }
                                        wdVar = wdVar2;
                                        if (!z2 || (((!z3 || z) && !z13) || ijc.z(user) || z14)) {
                                            z8 = (z4 || z || chat == null || !chat.creator) ? false : true;
                                            if (!z8) {
                                                uc0Var3 = uc0Var2;
                                                z9 = z8;
                                                if (user == null) {
                                                }
                                                if (z2) {
                                                }
                                                if (!z2) {
                                                }
                                                wd wdVar32 = wdVar;
                                                alertDialog$Builder.j(M0, new td() { // from class: ah
                                                    @Override // td
                                                    public final void r(wd wdVar4, int i) {
                                                        boolean z15 = z11;
                                                        final boolean z16 = z2;
                                                        final boolean[] zArr2 = zArr;
                                                        final xj7 xj7Var2 = xj7Var;
                                                        boolean z17 = true;
                                                        if (!z15 && !z16 && !z3) {
                                                            final TLRPC.User user2 = user;
                                                            boolean D = ijc.D(user2);
                                                            final e eVar2 = eVar;
                                                            final boolean z18 = z;
                                                            final TLRPC.Chat chat3 = chat;
                                                            final boolean z19 = z4;
                                                            final boolean z20 = z6;
                                                            final nvb nvbVar2 = nvbVar;
                                                            if (D) {
                                                                xj.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, xj7Var2, nvbVar2);
                                                                return;
                                                            }
                                                            if (user2 != null && zArr2[0]) {
                                                                gk7 a03 = gk7.a0(eVar2.getCurrentAccount());
                                                                a03.a.b(new gj7(a03, user2.id, new zj7() { // from class: te
                                                                    @Override // zj7
                                                                    public final void a(int i2) {
                                                                        boolean[] zArr3 = zArr2;
                                                                        xj7 xj7Var3 = xj7Var2;
                                                                        if (i2 < 50) {
                                                                            xj7Var3.i(zArr3[0]);
                                                                        } else {
                                                                            xj.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, xj7Var3, nvbVar2);
                                                                        }
                                                                    }
                                                                }, (byte) 0));
                                                                return;
                                                            }
                                                            if (se2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                                final p11 j2 = alertDialog$Builder.a.j(-1, true, true);
                                                                j2.d();
                                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                                tL_channels_getFutureCreatorAfterLeave.channel = qh7.i1(chat3);
                                                                final int i2 = currentAccount;
                                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                                sc scVar = new sc((byte) 0);
                                                                final Activity activity = parentActivity;
                                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, scVar, new fkc() { // from class: ue
                                                                    @Override // fkc
                                                                    public final void a(Object obj, Object obj2) {
                                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                                        p11.this.c(false);
                                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                        xj7 xj7Var3 = xj7Var2;
                                                                        if (user4 == null) {
                                                                            xj7Var3.i(z16 || zArr2[0]);
                                                                            return;
                                                                        }
                                                                        Activity activity2 = activity;
                                                                        TLRPC.Chat chat4 = chat3;
                                                                        hf hfVar = new hf(activity2, chat4, user4, i2, xj7Var3, nvbVar2, (byte) 0);
                                                                        jf jfVar = new jf(xj7Var3, (byte) 0);
                                                                        e eVar3 = eVar2;
                                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                            return;
                                                                        }
                                                                        Context context = eVar3.getContext();
                                                                        TLRPC.User f3 = uic.h(eVar3.getCurrentAccount()).f();
                                                                        boolean V = se2.V(chat4);
                                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                                        frameLayout.setClipToPadding(false);
                                                                        frameLayout.setClipChildren(false);
                                                                        gf0 gf0Var2 = new gf0(context);
                                                                        uc0 uc0Var7 = new uc0((nvb) null);
                                                                        uc0Var7.q(f3);
                                                                        gf0Var2.setRoundRadius(ul.M(30.0f));
                                                                        gf0Var2.g(f3, uc0Var7);
                                                                        frameLayout.addView(gf0Var2, n0f.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                        ImageView imageView = new ImageView(context);
                                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                        qwb.s(imageView, svb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                        frameLayout.addView(imageView, n0f.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                        fi fiVar = new fi(context);
                                                                        uc0 uc0Var8 = new uc0((nvb) null);
                                                                        uc0Var8.q(user4);
                                                                        fiVar.setRoundRadius(ul.M(30.0f));
                                                                        fiVar.g(user4, uc0Var8);
                                                                        frameLayout.addView(fiVar, n0f.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                        gf0 gf0Var3 = new gf0(context);
                                                                        uc0 uc0Var9 = new uc0((nvb) null);
                                                                        uc0Var9.p(chat4);
                                                                        gf0Var3.setRoundRadius(ul.M(12.0f));
                                                                        gf0Var3.g(chat4, uc0Var9);
                                                                        frameLayout.addView(gf0Var3, n0f.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                        wd wdVar5 = alertDialog$Builder2.a;
                                                                        wdVar5.M0 = -1.0f;
                                                                        wdVar5.W = frameLayout;
                                                                        wdVar5.S = fg6.M0(V ? 2131748744 : 2131748736, null);
                                                                        wdVar5.U = ul.U2(fg6.a0(null, null, V ? 2131748745 : 2131748737, ijc.r(user4), chat4.title));
                                                                        alertDialog$Builder2.g(fg6.M0(2131754195, null), new m0(hfVar, (byte) 10));
                                                                        alertDialog$Builder2.h(fg6.M0(2131752563, null), null);
                                                                        alertDialog$Builder2.j(fg6.M0(V ? 2131748748 : 2131748734, null), new m0(jfVar, (byte) 11));
                                                                        wdVar5.show();
                                                                        View f4 = wdVar5.f(-1);
                                                                        if (f4 instanceof TextView) {
                                                                            qwb.X((TextView) f4, svb.q7, null);
                                                                        }
                                                                    }
                                                                });
                                                                return;
                                                            }
                                                            xj7Var2 = xj7Var2;
                                                        }
                                                        if (!z16 && !zArr2[0]) {
                                                            z17 = false;
                                                        }
                                                        xj7Var2.i(z17);
                                                    }
                                                });
                                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                                eVar.showDialog(wdVar32);
                                                textView = (TextView) wdVar32.f(-1);
                                                if (textView == null) {
                                                }
                                            }
                                        } else {
                                            z8 = false;
                                        }
                                        ni2 ni2Var3 = new ni2(1, nvbVar, parentActivity);
                                        ni2VarArr[0] = ni2Var3;
                                        ni2Var3.setBackground(svb.M0(false));
                                        if (!z8) {
                                            if (!se2.T(chat) || chat.megagroup) {
                                                ni2VarArr[0].e(fg6.M0(2131751494, null), "", false, false, false);
                                            } else {
                                                ni2VarArr[0].e(fg6.M0(2131751515, null), "", false, false, false);
                                            }
                                            z10 = true;
                                        } else if (z) {
                                            z10 = true;
                                            ni2VarArr[0].e(fg6.a0(null, null, 2131752038, ijc.k(user, true)), "", false, false, false);
                                        } else {
                                            z10 = true;
                                            ni2VarArr[0].e(fg6.a0(null, null, 2131751483, ijc.k(user, true)), "", false, false, false);
                                        }
                                        ni2VarArr[0].setMultiline(z10);
                                        uc0Var3 = uc0Var2;
                                        ni2VarArr[0].setPadding(!fg6.a0 ? ul.M(16.0f) : ul.M(f2), ul.M(f), !fg6.a0 ? ul.M(f2) : ul.M(16.0f), ul.M(f));
                                        eiVar.addView(ni2VarArr[0], n0f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                        zg zgVar = new zg(z8, chat, alertDialog$Builder, zArr);
                                        ni2VarArr[0].setOnClickListener(new t(zArr, zgVar, (byte) 15));
                                        if (z5) {
                                            ni2 ni2Var4 = ni2VarArr[0];
                                            zArr[0] = true;
                                            ni2Var4.c(true, false);
                                            zgVar.run();
                                        }
                                        z9 = z8;
                                        if (user == null) {
                                        }
                                        if (z2) {
                                        }
                                        if (!z2) {
                                        }
                                        wd wdVar322 = wdVar;
                                        alertDialog$Builder.j(M0, new td() { // from class: ah
                                            @Override // td
                                            public final void r(wd wdVar4, int i) {
                                                boolean z15 = z11;
                                                final boolean z16 = z2;
                                                final boolean[] zArr2 = zArr;
                                                final xj7 xj7Var2 = xj7Var;
                                                boolean z17 = true;
                                                if (!z15 && !z16 && !z3) {
                                                    final TLRPC.User user2 = user;
                                                    boolean D = ijc.D(user2);
                                                    final e eVar2 = eVar;
                                                    final boolean z18 = z;
                                                    final TLRPC.Chat chat3 = chat;
                                                    final boolean z19 = z4;
                                                    final boolean z20 = z6;
                                                    final nvb nvbVar2 = nvbVar;
                                                    if (D) {
                                                        xj.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, xj7Var2, nvbVar2);
                                                        return;
                                                    }
                                                    if (user2 != null && zArr2[0]) {
                                                        gk7 a03 = gk7.a0(eVar2.getCurrentAccount());
                                                        a03.a.b(new gj7(a03, user2.id, new zj7() { // from class: te
                                                            @Override // zj7
                                                            public final void a(int i2) {
                                                                boolean[] zArr3 = zArr2;
                                                                xj7 xj7Var3 = xj7Var2;
                                                                if (i2 < 50) {
                                                                    xj7Var3.i(zArr3[0]);
                                                                } else {
                                                                    xj.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, xj7Var3, nvbVar2);
                                                                }
                                                            }
                                                        }, (byte) 0));
                                                        return;
                                                    }
                                                    if (se2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                        final p11 j2 = alertDialog$Builder.a.j(-1, true, true);
                                                        j2.d();
                                                        TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                        tL_channels_getFutureCreatorAfterLeave.channel = qh7.i1(chat3);
                                                        final int i2 = currentAccount;
                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                        sc scVar = new sc((byte) 0);
                                                        final Activity activity = parentActivity;
                                                        connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, scVar, new fkc() { // from class: ue
                                                            @Override // fkc
                                                            public final void a(Object obj, Object obj2) {
                                                                TLRPC.User user3 = (TLRPC.User) obj;
                                                                p11.this.c(false);
                                                                TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                                xj7 xj7Var3 = xj7Var2;
                                                                if (user4 == null) {
                                                                    xj7Var3.i(z16 || zArr2[0]);
                                                                    return;
                                                                }
                                                                Activity activity2 = activity;
                                                                TLRPC.Chat chat4 = chat3;
                                                                hf hfVar = new hf(activity2, chat4, user4, i2, xj7Var3, nvbVar2, (byte) 0);
                                                                jf jfVar = new jf(xj7Var3, (byte) 0);
                                                                e eVar3 = eVar2;
                                                                if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                                    return;
                                                                }
                                                                Context context = eVar3.getContext();
                                                                TLRPC.User f3 = uic.h(eVar3.getCurrentAccount()).f();
                                                                boolean V = se2.V(chat4);
                                                                FrameLayout frameLayout = new FrameLayout(context);
                                                                frameLayout.setClipToPadding(false);
                                                                frameLayout.setClipChildren(false);
                                                                gf0 gf0Var2 = new gf0(context);
                                                                uc0 uc0Var7 = new uc0((nvb) null);
                                                                uc0Var7.q(f3);
                                                                gf0Var2.setRoundRadius(ul.M(30.0f));
                                                                gf0Var2.g(f3, uc0Var7);
                                                                frameLayout.addView(gf0Var2, n0f.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                                ImageView imageView = new ImageView(context);
                                                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                                qwb.s(imageView, svb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                                frameLayout.addView(imageView, n0f.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                                fi fiVar = new fi(context);
                                                                uc0 uc0Var8 = new uc0((nvb) null);
                                                                uc0Var8.q(user4);
                                                                fiVar.setRoundRadius(ul.M(30.0f));
                                                                fiVar.g(user4, uc0Var8);
                                                                frameLayout.addView(fiVar, n0f.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                                gf0 gf0Var3 = new gf0(context);
                                                                uc0 uc0Var9 = new uc0((nvb) null);
                                                                uc0Var9.p(chat4);
                                                                gf0Var3.setRoundRadius(ul.M(12.0f));
                                                                gf0Var3.g(chat4, uc0Var9);
                                                                frameLayout.addView(gf0Var3, n0f.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                                wd wdVar5 = alertDialog$Builder2.a;
                                                                wdVar5.M0 = -1.0f;
                                                                wdVar5.W = frameLayout;
                                                                wdVar5.S = fg6.M0(V ? 2131748744 : 2131748736, null);
                                                                wdVar5.U = ul.U2(fg6.a0(null, null, V ? 2131748745 : 2131748737, ijc.r(user4), chat4.title));
                                                                alertDialog$Builder2.g(fg6.M0(2131754195, null), new m0(hfVar, (byte) 10));
                                                                alertDialog$Builder2.h(fg6.M0(2131752563, null), null);
                                                                alertDialog$Builder2.j(fg6.M0(V ? 2131748748 : 2131748734, null), new m0(jfVar, (byte) 11));
                                                                wdVar5.show();
                                                                View f4 = wdVar5.f(-1);
                                                                if (f4 instanceof TextView) {
                                                                    qwb.X((TextView) f4, svb.q7, null);
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                    xj7Var2 = xj7Var2;
                                                }
                                                if (!z16 && !zArr2[0]) {
                                                    z17 = false;
                                                }
                                                xj7Var2.i(z17);
                                            }
                                        });
                                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                        eVar.showDialog(wdVar322);
                                        textView = (TextView) wdVar322.f(-1);
                                        if (textView == null) {
                                        }
                                    } else {
                                        wdVar = wdVar2;
                                        uc0Var2 = uc0Var;
                                    }
                                } else {
                                    wdVar = wdVar2;
                                    uc0Var2 = uc0Var;
                                    f = 10.0f;
                                }
                                f2 = 8.0f;
                                if (z2) {
                                }
                                if (z4) {
                                }
                                if (!z8) {
                                }
                                ni2 ni2Var32 = new ni2(1, nvbVar, parentActivity);
                                ni2VarArr[0] = ni2Var32;
                                ni2Var32.setBackground(svb.M0(false));
                                if (!z8) {
                                }
                                ni2VarArr[0].setMultiline(z10);
                                uc0Var3 = uc0Var2;
                                ni2VarArr[0].setPadding(!fg6.a0 ? ul.M(16.0f) : ul.M(f2), ul.M(f), !fg6.a0 ? ul.M(f2) : ul.M(16.0f), ul.M(f));
                                eiVar.addView(ni2VarArr[0], n0f.d(-1, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
                                zg zgVar2 = new zg(z8, chat, alertDialog$Builder, zArr);
                                ni2VarArr[0].setOnClickListener(new t(zArr, zgVar2, (byte) 15));
                                if (z5) {
                                }
                                z9 = z8;
                                if (user == null) {
                                }
                                if (z2) {
                                }
                                if (!z2) {
                                }
                                wd wdVar3222 = wdVar;
                                alertDialog$Builder.j(M0, new td() { // from class: ah
                                    @Override // td
                                    public final void r(wd wdVar4, int i) {
                                        boolean z15 = z11;
                                        final boolean z16 = z2;
                                        final boolean[] zArr2 = zArr;
                                        final xj7 xj7Var2 = xj7Var;
                                        boolean z17 = true;
                                        if (!z15 && !z16 && !z3) {
                                            final TLRPC.User user2 = user;
                                            boolean D = ijc.D(user2);
                                            final e eVar2 = eVar;
                                            final boolean z18 = z;
                                            final TLRPC.Chat chat3 = chat;
                                            final boolean z19 = z4;
                                            final boolean z20 = z6;
                                            final nvb nvbVar2 = nvbVar;
                                            if (D) {
                                                xj.s(eVar2, z18, true, chat3, user2, false, z19, zArr2[0], z20, xj7Var2, nvbVar2);
                                                return;
                                            }
                                            if (user2 != null && zArr2[0]) {
                                                gk7 a03 = gk7.a0(eVar2.getCurrentAccount());
                                                a03.a.b(new gj7(a03, user2.id, new zj7() { // from class: te
                                                    @Override // zj7
                                                    public final void a(int i2) {
                                                        boolean[] zArr3 = zArr2;
                                                        xj7 xj7Var3 = xj7Var2;
                                                        if (i2 < 50) {
                                                            xj7Var3.i(zArr3[0]);
                                                        } else {
                                                            xj.s(e.this, z18, true, chat3, user2, false, z19, zArr3[0], z20, xj7Var3, nvbVar2);
                                                        }
                                                    }
                                                }, (byte) 0));
                                                return;
                                            }
                                            if (se2.T(chat3) && chat3.creator && !zArr2[0]) {
                                                final p11 j2 = alertDialog$Builder.a.j(-1, true, true);
                                                j2.d();
                                                TLRPC.TL_channels_getFutureCreatorAfterLeave tL_channels_getFutureCreatorAfterLeave = new TLRPC.TL_channels_getFutureCreatorAfterLeave();
                                                tL_channels_getFutureCreatorAfterLeave.channel = qh7.i1(chat3);
                                                final int i2 = currentAccount;
                                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                                                sc scVar = new sc((byte) 0);
                                                final Activity activity = parentActivity;
                                                connectionsManager.sendRequestTyped(tL_channels_getFutureCreatorAfterLeave, scVar, new fkc() { // from class: ue
                                                    @Override // fkc
                                                    public final void a(Object obj, Object obj2) {
                                                        TLRPC.User user3 = (TLRPC.User) obj;
                                                        p11.this.c(false);
                                                        TLRPC.User user4 = user3 instanceof TLRPC.TL_userEmpty ? null : user3;
                                                        xj7 xj7Var3 = xj7Var2;
                                                        if (user4 == null) {
                                                            xj7Var3.i(z16 || zArr2[0]);
                                                            return;
                                                        }
                                                        Activity activity2 = activity;
                                                        TLRPC.Chat chat4 = chat3;
                                                        hf hfVar = new hf(activity2, chat4, user4, i2, xj7Var3, nvbVar2, (byte) 0);
                                                        jf jfVar = new jf(xj7Var3, (byte) 0);
                                                        e eVar3 = eVar2;
                                                        if (eVar3 == null || eVar3.getParentActivity() == null || chat4 == null) {
                                                            return;
                                                        }
                                                        Context context = eVar3.getContext();
                                                        TLRPC.User f3 = uic.h(eVar3.getCurrentAccount()).f();
                                                        boolean V = se2.V(chat4);
                                                        FrameLayout frameLayout = new FrameLayout(context);
                                                        frameLayout.setClipToPadding(false);
                                                        frameLayout.setClipChildren(false);
                                                        gf0 gf0Var2 = new gf0(context);
                                                        uc0 uc0Var7 = new uc0((nvb) null);
                                                        uc0Var7.q(f3);
                                                        gf0Var2.setRoundRadius(ul.M(30.0f));
                                                        gf0Var2.g(f3, uc0Var7);
                                                        frameLayout.addView(gf0Var2, n0f.d(60, 60.0f, 17, -48.0f, 15.0f, 0.0f, 12.0f));
                                                        ImageView imageView = new ImageView(context);
                                                        imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                                        qwb.s(imageView, svb.d7, eVar3.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                                                        frameLayout.addView(imageView, n0f.d(24, 24.0f, 17, 0.0f, 15.0f, 0.0f, 12.0f));
                                                        fi fiVar = new fi(context);
                                                        uc0 uc0Var8 = new uc0((nvb) null);
                                                        uc0Var8.q(user4);
                                                        fiVar.setRoundRadius(ul.M(30.0f));
                                                        fiVar.g(user4, uc0Var8);
                                                        frameLayout.addView(fiVar, n0f.d(60, 60.0f, 17, 48.0f, 15.0f, 0.0f, 12.0f));
                                                        gf0 gf0Var3 = new gf0(context);
                                                        uc0 uc0Var9 = new uc0((nvb) null);
                                                        uc0Var9.p(chat4);
                                                        gf0Var3.setRoundRadius(ul.M(12.0f));
                                                        gf0Var3.g(chat4, uc0Var9);
                                                        frameLayout.addView(gf0Var3, n0f.d(24, 24.0f, 17, 72.0f, 26.0f, 0.0f, 0.0f));
                                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(context);
                                                        wd wdVar5 = alertDialog$Builder2.a;
                                                        wdVar5.M0 = -1.0f;
                                                        wdVar5.W = frameLayout;
                                                        wdVar5.S = fg6.M0(V ? 2131748744 : 2131748736, null);
                                                        wdVar5.U = ul.U2(fg6.a0(null, null, V ? 2131748745 : 2131748737, ijc.r(user4), chat4.title));
                                                        alertDialog$Builder2.g(fg6.M0(2131754195, null), new m0(hfVar, (byte) 10));
                                                        alertDialog$Builder2.h(fg6.M0(2131752563, null), null);
                                                        alertDialog$Builder2.j(fg6.M0(V ? 2131748748 : 2131748734, null), new m0(jfVar, (byte) 11));
                                                        wdVar5.show();
                                                        View f4 = wdVar5.f(-1);
                                                        if (f4 instanceof TextView) {
                                                            qwb.X((TextView) f4, svb.q7, null);
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                            xj7Var2 = xj7Var2;
                                        }
                                        if (!z16 && !zArr2[0]) {
                                            z17 = false;
                                        }
                                        xj7Var2.i(z17);
                                    }
                                });
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                eVar.showDialog(wdVar3222);
                                textView = (TextView) wdVar3222.f(-1);
                                if (textView == null) {
                                }
                            }

                            public static wd s0(e eVar, String str, CharSequence charSequence, String str2, boolean z, Runnable runnable) {
                                TextView textView;
                                wd M = M(eVar.getContext(), eVar.getResourceProvider(), str, charSequence, str2, runnable);
                                eVar.showDialog(M);
                                if (z && (textView = (TextView) M.f(-1)) != null) {
                                    qwb.X(textView, svb.q7, null);
                                }
                                return M;
                            }

                            public static wd t(Activity activity, final long j, final long j2, final int i, final Runnable runnable, nvb nvbVar) {
                                int i2;
                                SharedPreferences sharedPreferences = qh7.s1(uic.t0).Z3;
                                final String p = xv7.p(j, j2, false);
                                if (j != 0) {
                                    StringBuilder sb = new StringBuilder("color_");
                                    sb.append(p);
                                    i2 = sharedPreferences.contains(sb.toString()) ? ez6.g("color_", p, sharedPreferences, -16776961) : ai3.y(j) ? sharedPreferences.getInt("GroupLed", -16776961) : sharedPreferences.getInt("MessagesLed", -16776961);
                                } else {
                                    i2 = i == 1 ? sharedPreferences.getInt("MessagesLed", -16776961) : i == 0 ? sharedPreferences.getInt("GroupLed", -16776961) : i == 3 ? sharedPreferences.getInt("StoriesLed", -16776961) : (i == 5 || i == 4) ? sharedPreferences.getInt("ReactionsLed", -16776961) : sharedPreferences.getInt("ChannelLed", -16776961);
                                }
                                LinearLayout l = gu2.l(activity, 1);
                                String[] strArr = {fg6.M0(2131751970, null), fg6.M0(2131751975, null), fg6.M0(2131751964, null), fg6.M0(2131751976, null), fg6.M0(2131751977, null), fg6.M0(2131751978, null), fg6.M0(2131751966, null), fg6.M0(2131751971, null), fg6.M0(2131751965, null)};
                                final int[] iArr = {i2};
                                for (int i3 = 0; i3 < 9; i3++) {
                                    l99 l99Var = new l99(activity, nvbVar);
                                    l99Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
                                    l99Var.setTag(Integer.valueOf(i3));
                                    int i4 = qsb.e[i3];
                                    l99Var.a(i4, i4);
                                    l99Var.b(strArr[i3], i2 == qsb.f[i3]);
                                    l.addView(l99Var);
                                    l99Var.setOnClickListener(new bg(l, iArr));
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, activity);
                                String M0 = fg6.M0(2131748733, null);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = M0;
                                alertDialog$Builder.n(l);
                                alertDialog$Builder.j(fg6.M0(2131745223, null), new td() { // from class: cg
                                    @Override // td
                                    public final void r(wd wdVar2, int i5) {
                                        SharedPreferences.Editor edit = qh7.s1(uic.t0).Z3.edit();
                                        long j3 = j;
                                        int[] iArr2 = iArr;
                                        if (j3 != 0) {
                                            edit.putInt(f10.i("color_", p), iArr2[0]);
                                            xv7.n(uic.t0).f(j3, j2);
                                        } else {
                                            int i6 = i;
                                            if (i6 == 1) {
                                                edit.putInt("MessagesLed", iArr2[0]);
                                            } else if (i6 == 0) {
                                                edit.putInt("GroupLed", iArr2[0]);
                                            } else if (i6 == 3) {
                                                edit.putInt("StoriesLed", iArr2[0]);
                                            } else if (i6 == 5 || i6 == 4) {
                                                edit.putInt("ReactionLed", iArr2[0]);
                                            } else {
                                                edit.putInt("ChannelLed", iArr2[0]);
                                            }
                                            xv7.n(uic.t0).g(i6);
                                        }
                                        edit.commit();
                                        runnable.run();
                                    }
                                });
                                alertDialog$Builder.h(fg6.M0(2131748732, null), new zf(j, i, (Object) runnable, (byte) 1));
                                if (j != 0) {
                                    alertDialog$Builder.g(fg6.M0(2131751558, null), new o(p, runnable, (byte) 5));
                                }
                                return wdVar;
                            }

                            public static void t0(String str, e eVar) {
                                if (str == null) {
                                    return;
                                }
                                Toast.makeText((eVar == null || eVar.getParentActivity() == null) ? a.b : eVar.getParentActivity(), str, 1).show();
                            }

                            public static void u(e eVar, String str, String str2, String str3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
                                String M0 = fg6.M0(2131751746, null);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = M0;
                                wdVar.U = fg6.a0("ContactNotRegistered", null, 2131751747, nx2.m(0, str, str2));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                alertDialog$Builder.j(fg6.M0(2131748921, null), new of((byte) 0, str3, eVar));
                                eVar.showDialog(wdVar);
                            }

                            public static wd u0(Context context, String str, boolean z) {
                                if (context == null || str == null) {
                                    return null;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                String M0 = fg6.M0(R.string.AppName, null);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = M0;
                                wdVar.U = str;
                                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                if (z) {
                                    alertDialog$Builder.g(fg6.M0(2131743418, null), new eh(context, (byte) 1));
                                }
                                return alertDialog$Builder.o();
                            }

                            public static AlertDialog$Builder v(Activity activity, final zj7 zj7Var) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                                int i = svb.L5;
                                final byte b = 0;
                                alertDialog$Builder.l(R.raw.permission_request_contacts, 72, svb.x0(null, i, false), null);
                                alertDialog$Builder.m(i, null);
                                alertDialog$Builder.a.U = ul.U2(fg6.M0(2131751732, null));
                                alertDialog$Builder.j(fg6.M0(2131751731, null), new td() { // from class: jh
                                    @Override // td
                                    public final void r(wd wdVar, int i2) {
                                        byte b2 = b;
                                        zj7 zj7Var2 = zj7Var;
                                        switch (b2) {
                                            case 0:
                                                zj7Var2.a(1);
                                                break;
                                            default:
                                                zj7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                final byte b2 = 1;
                                alertDialog$Builder.g(fg6.M0(2131751730, null), new td() { // from class: jh
                                    @Override // td
                                    public final void r(wd wdVar, int i2) {
                                        byte b22 = b2;
                                        zj7 zj7Var2 = zj7Var;
                                        switch (b22) {
                                            case 0:
                                                zj7Var2.a(1);
                                                break;
                                            default:
                                                zj7Var2.a(0);
                                                break;
                                        }
                                    }
                                });
                                return alertDialog$Builder;
                            }

                            public static void v0(ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3) {
                                Calendar calendar = Calendar.getInstance();
                                calendar.set(2, ww7Var2.getValue());
                                calendar.set(1, ww7Var3.getValue());
                                ww7Var.setMinValue(1);
                                ww7Var.setMaxValue(calendar.getActualMaximum(5));
                            }

                            public static AlertDialog$Builder w(Context context, int i, int i2, int i3, int i4, int i5, int i6, String str, final boolean z, qf qfVar) {
                                if (context == null) {
                                    return null;
                                }
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                final ww7 ww7Var = new ww7(context, null);
                                final ww7 ww7Var2 = new ww7(context, null);
                                final ww7 ww7Var3 = new ww7(context, null);
                                linearLayout.addView(ww7Var2, n0f.l(0.3f, 0, -2));
                                final byte b = 0;
                                ww7Var2.setOnScrollListener(new tw7() { // from class: eg
                                    @Override // tw7
                                    public final void b(int i7) {
                                        byte b2 = b;
                                        ww7 ww7Var4 = ww7Var3;
                                        ww7 ww7Var5 = ww7Var;
                                        ww7 ww7Var6 = ww7Var2;
                                        boolean z2 = z;
                                        switch (b2) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    xj.d(ww7Var6, ww7Var5, ww7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    xj.d(ww7Var6, ww7Var5, ww7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    xj.d(ww7Var6, ww7Var5, ww7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                ww7Var.setMinValue(0);
                                ww7Var.setMaxValue(11);
                                linearLayout.addView(ww7Var, n0f.l(0.3f, 0, -2));
                                ww7Var.setFormatter(new e((byte) 22));
                                ww7Var.setOnValueChangedListener(new fg(ww7Var2, ww7Var, ww7Var3, (byte) 0));
                                final byte b2 = 1;
                                ww7Var.setOnScrollListener(new tw7() { // from class: eg
                                    @Override // tw7
                                    public final void b(int i7) {
                                        byte b22 = b2;
                                        ww7 ww7Var4 = ww7Var3;
                                        ww7 ww7Var5 = ww7Var;
                                        ww7 ww7Var6 = ww7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i7 == 0) {
                                                    xj.d(ww7Var6, ww7Var5, ww7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i7 == 0) {
                                                    xj.d(ww7Var6, ww7Var5, ww7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i7 == 0) {
                                                    xj.d(ww7Var6, ww7Var5, ww7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                Calendar calendar = Calendar.getInstance();
                                calendar.setTimeInMillis(System.currentTimeMillis());
                                int i7 = calendar.get(1);
                                ww7Var3.setMinValue(i + i7);
                                ww7Var3.setMaxValue(i2 + i7);
                                ww7Var3.setValue(i7 + i3);
                                linearLayout.addView(ww7Var3, n0f.l(0.4f, 0, -2));
                                ww7Var3.setOnValueChangedListener(new fg(ww7Var2, ww7Var, ww7Var3, (byte) 1));
                                final byte b3 = 2;
                                ww7Var3.setOnScrollListener(new tw7() { // from class: eg
                                    @Override // tw7
                                    public final void b(int i72) {
                                        byte b22 = b3;
                                        ww7 ww7Var4 = ww7Var3;
                                        ww7 ww7Var5 = ww7Var;
                                        ww7 ww7Var6 = ww7Var2;
                                        boolean z2 = z;
                                        switch (b22) {
                                            case 0:
                                                if (z2 && i72 == 0) {
                                                    xj.d(ww7Var6, ww7Var5, ww7Var4);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (z2 && i72 == 0) {
                                                    xj.d(ww7Var6, ww7Var5, ww7Var4);
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (z2 && i72 == 0) {
                                                    xj.d(ww7Var6, ww7Var5, ww7Var4);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                v0(ww7Var2, ww7Var, ww7Var3);
                                if (z) {
                                    d(ww7Var2, ww7Var, ww7Var3);
                                }
                                if (i4 != -1) {
                                    ww7Var2.setValue(i4);
                                    ww7Var.setValue(i5);
                                    ww7Var3.setValue(i6);
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                alertDialog$Builder.a.S = str;
                                alertDialog$Builder.n(linearLayout);
                                alertDialog$Builder.j(fg6.M0(2131745223, null), new gg(z, ww7Var2, ww7Var, ww7Var3, qfVar));
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                return alertDialog$Builder;
                            }

                            public static void x(Context context, String str, String str2, long j, vj vjVar) {
                                if (context == null) {
                                    return;
                                }
                                int x0 = svb.x0(null, svb.j5, false);
                                int x02 = svb.x0(null, svb.h5, false);
                                svb.x0(null, svb.yj, false);
                                svb.x0(null, svb.Cj, false);
                                svb.x0(null, svb.E8, false);
                                svb.x0(null, svb.G8, false);
                                svb.x0(null, svb.i6, false);
                                int x03 = svb.x0(null, svb.Hi, false);
                                int x04 = svb.x0(null, svb.Di, false);
                                int x05 = svb.x0(null, svb.Fi, false);
                                in6 in6Var = new in6(context, null);
                                ((qy0) in6Var.a).u0 = false;
                                ww7 ww7Var = new ww7(context, null);
                                ww7Var.setTextColor(x0);
                                ww7Var.setTextOffset(ul.M(10.0f));
                                ww7Var.setItemCount(5);
                                ti tiVar = new ti(context, null);
                                tiVar.setItemCount(5);
                                tiVar.setTextColor(x0);
                                tiVar.setTextOffset(-ul.M(10.0f));
                                vi viVar = new vi(context, null);
                                viVar.setItemCount(5);
                                viVar.setTextColor(x0);
                                viVar.setTextOffset(-ul.M(34.0f));
                                ww7 ww7Var2 = ww7Var;
                                oi oiVar = new oi(context, ww7Var2, tiVar, viVar, (byte) 2);
                                oiVar.setOrientation(1);
                                FrameLayout frameLayout = new FrameLayout(context);
                                oiVar.addView(frameLayout, n0f.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView = new TextView(context);
                                textView.setText(str);
                                textView.setTextColor(x0);
                                textView.setTextSize(1, 20.0f);
                                textView.setTypeface(ul.o());
                                frameLayout.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView.setOnTouchListener(new r8((byte) 4));
                                LinearLayout linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                oiVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                                Calendar calendar = Calendar.getInstance();
                                zb zbVar = new zb(context, (byte) 2);
                                linearLayout.addView(ww7Var2, n0f.l(0.5f, 0, yt7.s4));
                                ww7Var2.setMinValue(0);
                                ww7Var2.setMaxValue(365);
                                ww7Var2.setWrapSelectorWheel(false);
                                ww7Var2.setFormatter(new e((byte) 25));
                                we weVar = new we((Object) ww7Var2, (Object) tiVar, (Object) viVar, (byte) 1);
                                ww7Var2.setOnValueChangedListener(weVar);
                                tiVar.setMinValue(0);
                                tiVar.setMaxValue(23);
                                linearLayout.addView(tiVar, n0f.l(0.2f, 0, yt7.s4));
                                tiVar.setFormatter(new e((byte) 26));
                                tiVar.setOnValueChangedListener(weVar);
                                viVar.setMinValue(0);
                                viVar.setMaxValue(59);
                                viVar.setValue(0);
                                viVar.setFormatter(new e((byte) 27));
                                linearLayout.addView(viVar, n0f.l(0.3f, 0, yt7.s4));
                                viVar.setOnValueChangedListener(weVar);
                                if (j > 0 && j != 2147483646) {
                                    long j2 = j * 1000;
                                    calendar.setTimeInMillis(System.currentTimeMillis());
                                    calendar.set(12, 0);
                                    calendar.set(13, 0);
                                    calendar.set(14, 0);
                                    calendar.set(11, 0);
                                    int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                                    calendar.setTimeInMillis(j2);
                                    if (timeInMillis >= 0) {
                                        viVar.setValue(calendar.get(12));
                                        tiVar.setValue(calendar.get(11));
                                        ww7Var2 = ww7Var2;
                                        ww7Var2.setValue(timeInMillis);
                                    } else {
                                        ww7Var2 = ww7Var2;
                                    }
                                }
                                g(null, null, 0L, 0L, 0, ww7Var2, tiVar, viVar);
                                zbVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                                zbVar.setGravity(17);
                                zbVar.setTextColor(x03);
                                zbVar.setTextSize(1, 14.0f);
                                zbVar.setTypeface(ul.o());
                                int M = ul.M(8.0f);
                                zbVar.setBackgroundDrawable(svb.i0(M, M, M, M, x04, x05, x05));
                                zbVar.setText(str2);
                                oiVar.addView(zbVar, n0f.t(-1, 48, 83, 16, 15, 16, 16));
                                zbVar.setOnClickListener(new lg(ww7Var2, tiVar, viVar, calendar, vjVar, in6Var, (byte) 0));
                                qy0 qy0Var = (qy0) in6Var.a;
                                qy0Var.N = oiVar;
                                qy0Var.show();
                                qy0Var.o0(x02);
                                qy0Var.G(x02);
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:415:0x0205, code lost:
                            
                                if (java.lang.Math.abs(r11 - r0.k.date) > 86400) goto L92;
                             */
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:154:0x06b0  */
                            /* JADX WARN: Removed duplicated region for block: B:157:0x06fc  */
                            /* JADX WARN: Removed duplicated region for block: B:160:0x07d4  */
                            /* JADX WARN: Removed duplicated region for block: B:171:0x0879  */
                            /* JADX WARN: Removed duplicated region for block: B:175:0x0945  */
                            /* JADX WARN: Removed duplicated region for block: B:178:0x0953  */
                            /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:181:0x08b5  */
                            /* JADX WARN: Removed duplicated region for block: B:194:0x0814  */
                            /* JADX WARN: Removed duplicated region for block: B:222:0x0714  */
                            /* JADX WARN: Removed duplicated region for block: B:258:0x06d7  */
                            /* JADX WARN: Type inference failed for: r8v31 */
                            /* JADX WARN: Type inference failed for: r8v32, types: [java.lang.String, nvb, td] */
                            /* JADX WARN: Type inference failed for: r8v34 */
                            /* JADX WARN: Type inference failed for: r8v57 */
                            /* JADX WARN: Type inference failed for: r8v58 */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public static void y(final e eVar, final TLRPC.User user, final TLRPC.Chat chat, final TLRPC.EncryptedChat encryptedChat, final TLRPC.ChatFull chatFull, final long j, final k97 k97Var, final SparseArray[] sparseArrayArr, final f97 f97Var, final int i, final int i2, TLRPC.ChannelParticipant[] channelParticipantArr, final Runnable runnable, final nn1 nn1Var, final nvb nvbVar) {
                                Activity parentActivity;
                                boolean z;
                                long j2;
                                boolean z2;
                                boolean z3;
                                boolean z4;
                                int i3;
                                int i4;
                                boolean z5;
                                boolean z6;
                                boolean z7;
                                boolean z8;
                                int i5;
                                wd wdVar;
                                int i6;
                                boolean z9;
                                boolean z10;
                                boolean z11;
                                ni2 ni2Var;
                                String str;
                                int i7;
                                int i8;
                                TLRPC.MessageAction messageAction;
                                final boolean z12;
                                wd wdVar2;
                                String str2;
                                boolean z13;
                                String str3;
                                ?? r8;
                                AlertDialog$Builder alertDialog$Builder;
                                TextView textView;
                                TextView textView2;
                                int i9;
                                int i10;
                                boolean z14;
                                TLRPC.MessageAction messageAction2;
                                int i11;
                                int i12;
                                final int i13;
                                TLRPC.Message message;
                                int i14;
                                k97 k97Var2 = k97Var;
                                boolean z15 = i2 == 1;
                                boolean z16 = i2 == 3;
                                if (eVar == null) {
                                    return;
                                }
                                if ((user == null && chat == null && encryptedChat == null) || (parentActivity = eVar.getParentActivity()) == null) {
                                    return;
                                }
                                final int currentAccount = eVar.getCurrentAccount();
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, nvbVar, parentActivity);
                                float f = nn1Var != null ? 0.5f : 0.6f;
                                wd wdVar3 = alertDialog$Builder2.a;
                                wdVar3.O0 = f;
                                int size = f97Var != null ? f97Var.d.size() : k97Var2 != null ? 1 : sparseArrayArr[1].size() + sparseArrayArr[0].size();
                                if (encryptedChat != null) {
                                    z = z16;
                                    j2 = ai3.E(encryptedChat.id);
                                } else {
                                    z = z16;
                                    j2 = user != null ? user.id : -chat.id;
                                }
                                if (z15) {
                                    if (k97Var2 == null || (message = k97Var2.k) == null || (i14 = message.schedule_repeat_period) <= 0) {
                                        if (f97Var != null) {
                                            ArrayList arrayList = f97Var.d;
                                            if (!arrayList.isEmpty() && arrayList.get(0) != null && ((k97) arrayList.get(0)).k != null && ((k97) arrayList.get(0)).k.schedule_repeat_period > 0) {
                                                int i15 = ((k97) arrayList.get(0)).k.date;
                                                i13 = ((k97) arrayList.get(0)).k.schedule_repeat_period;
                                                i12 = i15;
                                            }
                                        }
                                        i12 = 0;
                                        i13 = 0;
                                    } else {
                                        i12 = message.date;
                                        i13 = i14;
                                    }
                                    if (i12 > 0 && i13 > 0) {
                                        String a0 = fg6.a0(null, null, 2131748261, Integer.valueOf(i13));
                                        if (i13 == 31536000) {
                                            a0 = fg6.M0(2131748257, null);
                                        } else if (i13 >= 2592000) {
                                            a0 = fg6.G(i13 / 2592000, "MessageScheduledRepeatDeletePostponeMonths", new Object[0]);
                                        } else if (i13 >= 604800) {
                                            a0 = fg6.G(i13 / 604800, "MessageScheduledRepeatDeletePostponeWeeks", new Object[0]);
                                        } else if (i13 >= 86400) {
                                            a0 = fg6.G(i13 / 86400, "MessageScheduledRepeatDeletePostponeDays", new Object[0]);
                                        }
                                        String str4 = a0;
                                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, nvbVar, parentActivity);
                                        String M0 = fg6.M0(2131748255, null);
                                        wd wdVar4 = alertDialog$Builder3.a;
                                        wdVar4.S = M0;
                                        wdVar4.U = fg6.M0(2131748256, null);
                                        final int i16 = i12;
                                        alertDialog$Builder3.g(str4, new td() { // from class: nh
                                            @Override // td
                                            public final void r(wd wdVar5, int i17) {
                                                f97 f97Var2 = f97.this;
                                                int i18 = currentAccount;
                                                e eVar2 = eVar;
                                                int i19 = i16;
                                                int i20 = i13;
                                                if (f97Var2 != null) {
                                                    ArrayList arrayList2 = f97Var2.d;
                                                    if (!arrayList2.isEmpty()) {
                                                        vea.B(i18).t((k97) arrayList2.get(0), eVar2, i19 + i20, i20);
                                                        return;
                                                    }
                                                }
                                                vea.B(i18).t(k97Var, eVar2, i19 + i20, i20);
                                            }
                                        });
                                        final long j3 = j2;
                                        final boolean z17 = z;
                                        alertDialog$Builder3.h(fg6.M0(2131748268, null), new td() { // from class: rh
                                            @Override // td
                                            public final void r(wd wdVar5, int i17) {
                                                SparseArray[] sparseArrayArr2;
                                                ArrayList arrayList2;
                                                int i18;
                                                long j4;
                                                ArrayList arrayList3;
                                                TLRPC.Peer peer;
                                                int i19;
                                                long j5;
                                                ArrayList arrayList4;
                                                boolean z18 = z17;
                                                int i20 = currentAccount;
                                                long e = z18 ? uic.h(i20).e() : j3;
                                                k97 k97Var3 = k97Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j6 = j;
                                                int i21 = i;
                                                int i22 = i2;
                                                ArrayList arrayList5 = null;
                                                if (k97Var3 != null) {
                                                    ArrayList arrayList6 = new ArrayList();
                                                    f97 f97Var2 = f97Var;
                                                    if (f97Var2 != null) {
                                                        ArrayList arrayList7 = f97Var2.d;
                                                        int i23 = 0;
                                                        while (i23 < arrayList7.size()) {
                                                            k97 k97Var4 = (k97) arrayList7.get(i23);
                                                            arrayList6.add(Integer.valueOf(k97Var4.f1()));
                                                            if (encryptedChat2 != null) {
                                                                arrayList4 = arrayList6;
                                                                if (k97Var4.k.random_id == 0 || k97Var4.D == 10) {
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                } else {
                                                                    if (arrayList5 == null) {
                                                                        arrayList5 = new ArrayList();
                                                                    }
                                                                    ArrayList arrayList8 = arrayList5;
                                                                    i19 = i20;
                                                                    j5 = e;
                                                                    arrayList8.add(Long.valueOf(k97Var4.k.random_id));
                                                                    arrayList5 = arrayList8;
                                                                }
                                                            } else {
                                                                i19 = i20;
                                                                j5 = e;
                                                                arrayList4 = arrayList6;
                                                            }
                                                            i23++;
                                                            arrayList6 = arrayList4;
                                                            i20 = i19;
                                                            e = j5;
                                                        }
                                                        i18 = i20;
                                                        j4 = e;
                                                    } else {
                                                        i18 = i20;
                                                        j4 = e;
                                                        arrayList6.add(Integer.valueOf(k97Var3.f1()));
                                                        if (encryptedChat2 != null && k97Var3.k.random_id != 0 && k97Var3.D != 10) {
                                                            ArrayList arrayList9 = new ArrayList();
                                                            arrayList9.add(Long.valueOf(k97Var3.k.random_id));
                                                            arrayList3 = arrayList9;
                                                            qh7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = k97Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                        }
                                                    }
                                                    arrayList3 = arrayList5;
                                                    qh7.s1(i18).X(arrayList6, arrayList3, encryptedChat2, (j6 == 0 && (peer = k97Var3.k.peer_id) != null && peer.chat_id == (-j6)) ? j6 : j4, i21, true, i22);
                                                } else {
                                                    long j7 = e;
                                                    int i24 = 1;
                                                    while (i24 >= 0) {
                                                        ArrayList arrayList10 = new ArrayList();
                                                        int i25 = 0;
                                                        while (true) {
                                                            sparseArrayArr2 = sparseArrayArr;
                                                            if (i25 >= sparseArrayArr2[i24].size()) {
                                                                break;
                                                            }
                                                            arrayList10.add(Integer.valueOf(sparseArrayArr2[i24].keyAt(i25)));
                                                            i25++;
                                                        }
                                                        if (encryptedChat2 != null) {
                                                            ArrayList arrayList11 = new ArrayList();
                                                            for (int i26 = 0; i26 < sparseArrayArr2[i24].size(); i26++) {
                                                                k97 k97Var5 = (k97) sparseArrayArr2[i24].valueAt(i26);
                                                                long j8 = k97Var5.k.random_id;
                                                                if (j8 != 0 && k97Var5.D != 10) {
                                                                    arrayList11.add(Long.valueOf(j8));
                                                                }
                                                            }
                                                            arrayList2 = arrayList11;
                                                        } else {
                                                            arrayList2 = null;
                                                        }
                                                        qh7.s1(i20).X(arrayList10, arrayList2, encryptedChat2, (i24 != 1 || j6 == 0) ? j7 : j6, i21, true, i22);
                                                        sparseArrayArr2[i24].clear();
                                                        i24--;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        });
                                        alertDialog$Builder3.j(fg6.M0(2131752563, null), null);
                                        alertDialog$Builder3.c(-2);
                                        alertDialog$Builder3.c(-3);
                                        final byte b = 2;
                                        wdVar4.O = new DialogInterface.OnDismissListener() { // from class: oh
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b2 = b;
                                                nn1 nn1Var2 = nn1Var;
                                                switch (b2) {
                                                    case 0:
                                                        nn1Var2.run();
                                                        break;
                                                    case 1:
                                                        if (nn1Var2 != null) {
                                                            nn1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (nn1Var2 != null) {
                                                            nn1Var2.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        alertDialog$Builder3.o();
                                        return;
                                    }
                                    k97Var2 = k97Var;
                                }
                                final nn1 nn1Var2 = nn1Var;
                                final int i17 = currentAccount;
                                int currentTime = ConnectionsManager.getInstance(i17).getCurrentTime();
                                qh7.s1(i17).n4.h.g(TimeUnit.SECONDS);
                                if (k97Var2 != null) {
                                    z3 = !k97Var2.U2() || Math.abs(currentTime - k97Var2.k.date) > 86400;
                                    if (k97Var2.Q3()) {
                                        TLRPC.Message message2 = k97Var2.k;
                                        z4 = message2.paid_suggested_post_stars;
                                        z2 = message2.paid_suggested_post_ton;
                                    } else {
                                        z4 = false;
                                        z2 = false;
                                    }
                                } else {
                                    int i18 = 0;
                                    z2 = false;
                                    boolean z18 = false;
                                    boolean z19 = false;
                                    while (i18 < 2) {
                                        int i19 = 0;
                                        while (true) {
                                            i3 = i18;
                                            if (i19 < sparseArrayArr[i18].size()) {
                                                k97 k97Var3 = (k97) sparseArrayArr[i3].valueAt(i19);
                                                if (k97Var3.U2()) {
                                                    i4 = i19;
                                                } else {
                                                    i4 = i19;
                                                }
                                                z18 = true;
                                                if (k97Var3.Q3()) {
                                                    TLRPC.Message message3 = k97Var3.k;
                                                    z19 |= message3.paid_suggested_post_stars;
                                                    z2 |= message3.paid_suggested_post_ton;
                                                }
                                                i19 = i4 + 1;
                                                i18 = i3;
                                            }
                                        }
                                        i18 = i3 + 1;
                                    }
                                    z3 = z18;
                                    z4 = z19;
                                }
                                if (f97Var != null) {
                                    ArrayList arrayList2 = f97Var.d;
                                    z6 = z4;
                                    z5 = z3;
                                    int i20 = 0;
                                    while (i20 < arrayList2.size()) {
                                        k97 k97Var4 = (k97) arrayList2.get(i20);
                                        if (k97Var4.Q3()) {
                                            TLRPC.Message message4 = k97Var4.k;
                                            i11 = i20;
                                            z6 |= message4.paid_suggested_post_stars;
                                            z2 |= message4.paid_suggested_post_ton;
                                        } else {
                                            i11 = i20;
                                        }
                                        i20 = i11 + 1;
                                    }
                                } else {
                                    z5 = z3;
                                    z6 = z4;
                                }
                                final boolean[] zArr = new boolean[1];
                                boolean z20 = user != null && qh7.s1(i17).X2;
                                int i21 = user != null ? qh7.s1(i17).W2 : qh7.s1(i17).V2;
                                if (encryptedChat == null && user != null && z20) {
                                    z7 = z20;
                                    if (i21 == Integer.MAX_VALUE) {
                                        z8 = true;
                                        if (chat != null || !chat.megagroup || z15 || z) {
                                            i5 = i17;
                                            if (!z15 || z || se2.T(chat) || encryptedChat != null) {
                                                wdVar = wdVar3;
                                                i6 = 0;
                                                z9 = false;
                                            } else {
                                                if ((user == null || user.id == uic.h(i5).e() || (user.bot && !user.support)) && chat == null) {
                                                    i6 = 0;
                                                    z11 = false;
                                                } else if (k97Var2 != null) {
                                                    i6 = (k97Var2.n4() || !((messageAction = k97Var2.k.action) == null || (messageAction instanceof TLRPC.TL_messageActionEmpty) || (messageAction instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction instanceof TLRPC.TL_messageActionPinMessage) || (messageAction instanceof TLRPC.TL_messageActionGeoProximityReached) || (messageAction instanceof TLRPC.TL_messageActionSetChatTheme)) || (!(k97Var2.O3() || z7 || se2.N(chat)) || currentTime - k97Var2.k.date > i21)) ? 0 : 1;
                                                    z11 = !k97Var2.O3();
                                                } else {
                                                    int i22 = 1;
                                                    z11 = false;
                                                    int i23 = 0;
                                                    while (i22 >= 0) {
                                                        int i24 = 0;
                                                        while (true) {
                                                            i8 = i22;
                                                            if (i24 < sparseArrayArr[i22].size()) {
                                                                k97 k97Var5 = (k97) sparseArrayArr[i8].valueAt(i24);
                                                                int i25 = i24;
                                                                TLRPC.MessageAction messageAction3 = k97Var5.k.action;
                                                                boolean z21 = z11;
                                                                if ((messageAction3 == null || (messageAction3 instanceof TLRPC.TL_messageActionEmpty) || (messageAction3 instanceof TLRPC.TL_messageActionPhoneCall) || (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) || (messageAction3 instanceof TLRPC.TL_messageActionGeoProximityReached)) && ((k97Var5.O3() || z7 || (chat != null && se2.w(2, chat))) && currentTime - k97Var5.k.date <= i21)) {
                                                                    i23++;
                                                                    if (!z21 && !k97Var5.O3()) {
                                                                        z11 = true;
                                                                        i24 = i25 + 1;
                                                                        i22 = i8;
                                                                    }
                                                                }
                                                                z11 = z21;
                                                                i24 = i25 + 1;
                                                                i22 = i8;
                                                            }
                                                        }
                                                        i22 = i8 - 1;
                                                    }
                                                    i6 = i23;
                                                }
                                                if (i6 <= 0 || !z5 || (user != null && ijc.z(user))) {
                                                    wdVar = wdVar3;
                                                    z9 = z11;
                                                } else {
                                                    FrameLayout frameLayout = new FrameLayout(parentActivity);
                                                    ni2 ni2Var2 = new ni2(1, nvbVar, parentActivity);
                                                    ni2Var2.setBackgroundDrawable(svb.M0(false));
                                                    if (z8) {
                                                        ni2Var = ni2Var2;
                                                        ni2Var.e(fg6.a0("DeleteMessagesOptionAlso", null, 2131751483, ijc.k(user, true)), "", false, false, false);
                                                    } else {
                                                        ni2Var = ni2Var2;
                                                        if (chat == null) {
                                                            str = null;
                                                            i7 = 2131751484;
                                                        } else if (z11 || i6 == size) {
                                                            ni2Var.e(fg6.M0(2131751498, null), "", false, false, false);
                                                        } else {
                                                            i7 = 2131751484;
                                                            str = null;
                                                        }
                                                        ni2Var.e(fg6.M0(i7, str), "", false, false, false);
                                                    }
                                                    ni2 ni2Var3 = ni2Var;
                                                    ni2Var3.setPadding(fg6.a0 ? ul.M(16.0f) : ul.M(8.0f), 0, fg6.a0 ? ul.M(8.0f) : ul.M(16.0f), 0);
                                                    frameLayout.addView(ni2Var3, n0f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                    ni2Var3.setOnClickListener(new re(zArr, (byte) 4));
                                                    alertDialog$Builder2.n(frameLayout);
                                                    wdVar3.H = (byte) 9;
                                                    wdVar = wdVar3;
                                                    z9 = z11;
                                                    z10 = true;
                                                }
                                            }
                                            z10 = false;
                                        } else {
                                            ArrayList arrayList3 = new ArrayList();
                                            if (k97Var2 != null) {
                                                TLRPC.MessageAction messageAction4 = k97Var2.k.action;
                                                if (messageAction4 == null || (messageAction4 instanceof TLRPC.TL_messageActionEmpty) || (messageAction4 instanceof TLRPC.TL_messageActionChatDeleteUser) || (messageAction4 instanceof TLRPC.TL_messageActionChatJoinedByLink) || (messageAction4 instanceof TLRPC.TL_messageActionChatAddUser)) {
                                                    if (f97Var != null) {
                                                        arrayList3.addAll(f97Var.d);
                                                    } else {
                                                        arrayList3.add(k97Var2);
                                                    }
                                                }
                                                i9 = (!k97Var2.n4() && k97.B0(k97Var2.k) == j && ((messageAction2 = k97Var2.k.action) == null || (messageAction2 instanceof TLRPC.TL_messageActionEmpty)) && k97Var2.O3() && currentTime - k97Var2.k.date <= i21) ? 1 : 0;
                                            } else {
                                                int i26 = 1;
                                                int i27 = 0;
                                                while (i26 >= 0) {
                                                    int i28 = i27;
                                                    int i29 = 0;
                                                    while (i29 < sparseArrayArr[i26].size()) {
                                                        k97 k97Var6 = (k97) sparseArrayArr[i26].valueAt(i29);
                                                        int i30 = i29;
                                                        if (i26 == 1 && k97Var6.O3()) {
                                                            TLRPC.Message message5 = k97Var6.k;
                                                            i10 = i26;
                                                            if (message5.action == null && currentTime - message5.date <= i21) {
                                                                i28++;
                                                            }
                                                        } else {
                                                            i10 = i26;
                                                        }
                                                        arrayList3.add(k97Var6);
                                                        i29 = i30 + 1;
                                                        i26 = i10;
                                                    }
                                                    i26--;
                                                    i27 = i28;
                                                }
                                                i9 = i27;
                                            }
                                            int i31 = i9;
                                            byte b2 = 0;
                                            ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList3).filter(new sh(b2)).mapToLong(new th(b2)).distinct().mapToObj(new LongFunction() { // from class: uh
                                                @Override // java.util.function.LongFunction
                                                public final Object apply(long j4) {
                                                    int i32 = i17;
                                                    return j4 > 0 ? qh7.s1(i32).X1(Long.valueOf(j4)) : qh7.s1(i32).M0(Long.valueOf(-j4));
                                                }
                                            }).filter(new sh((byte) 1)).filter(new vh((byte) 0, uic.h(i17).e())).collect(Collectors.toCollection(new gn1((byte) 0)));
                                            if (!arrayList4.isEmpty()) {
                                                if (channelParticipantArr != null) {
                                                    rg3 rg3Var = new rg3(eVar, chat, arrayList3, arrayList4, channelParticipantArr, j, i, i2, false, runnable);
                                                    if (nn1Var2 != null) {
                                                        final byte b3 = 0;
                                                        rg3Var.G0 = new DialogInterface.OnDismissListener() { // from class: oh
                                                            @Override // android.content.DialogInterface.OnDismissListener
                                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                                byte b22 = b3;
                                                                nn1 nn1Var22 = nn1Var2;
                                                                switch (b22) {
                                                                    case 0:
                                                                        nn1Var22.run();
                                                                        break;
                                                                    case 1:
                                                                        if (nn1Var22 != null) {
                                                                            nn1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                    default:
                                                                        if (nn1Var22 != null) {
                                                                            nn1Var22.run();
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                    }
                                                    rg3Var.show();
                                                    return;
                                                }
                                                final wd[] wdVarArr = {new wd(3, null, parentActivity)};
                                                final int size2 = arrayList4.size();
                                                final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[size2];
                                                int[] iArr = new int[size2];
                                                int[] iArr2 = new int[1];
                                                final int i32 = 0;
                                                while (i32 < size2) {
                                                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                                                    tL_channels_getParticipant.channel = qh7.i1(chat);
                                                    tL_channels_getParticipant.participant = qh7.k1((TLObject) arrayList4.get(i32));
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i17);
                                                    ArrayList arrayList5 = arrayList4;
                                                    final int[] iArr3 = iArr2;
                                                    final int[] iArr4 = iArr;
                                                    final nn1 nn1Var3 = nn1Var2;
                                                    RequestDelegate requestDelegate = new RequestDelegate() { // from class: wh
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            final int[] iArr5 = iArr3;
                                                            final int[] iArr6 = iArr4;
                                                            final int i33 = i32;
                                                            final TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                                            final int i34 = size2;
                                                            final wd[] wdVarArr2 = wdVarArr;
                                                            final e eVar2 = eVar;
                                                            final TLRPC.User user2 = user;
                                                            final TLRPC.Chat chat2 = chat;
                                                            final TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                            final TLRPC.ChatFull chatFull2 = chatFull;
                                                            final long j4 = j;
                                                            final k97 k97Var7 = k97Var;
                                                            final SparseArray[] sparseArrayArr2 = sparseArrayArr;
                                                            final f97 f97Var2 = f97Var;
                                                            final int i35 = i;
                                                            final int i36 = i2;
                                                            final Runnable runnable2 = runnable;
                                                            final nn1 nn1Var4 = nn1Var3;
                                                            final nvb nvbVar2 = nvbVar;
                                                            ul.e3(new Runnable() { // from class: df
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    wd[] wdVarArr3 = wdVarArr2;
                                                                    int[] iArr7 = iArr5;
                                                                    iArr7[0] = iArr7[0] + 1;
                                                                    int[] iArr8 = iArr6;
                                                                    int i37 = i33;
                                                                    iArr8[i37] = 0;
                                                                    TLObject tLObject2 = tLObject;
                                                                    TLRPC.ChannelParticipant[] channelParticipantArr4 = channelParticipantArr3;
                                                                    if (tLObject2 != null) {
                                                                        channelParticipantArr4[i37] = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                                    }
                                                                    if (iArr7[0] == i34) {
                                                                        try {
                                                                            wdVarArr3[0].dismiss();
                                                                        } catch (Throwable unused) {
                                                                        }
                                                                        wdVarArr3[0] = null;
                                                                        xj.y(eVar2, user2, chat2, encryptedChat2, chatFull2, j4, k97Var7, sparseArrayArr2, f97Var2, i35, i36, channelParticipantArr4, runnable2, nn1Var4, nvbVar2);
                                                                    }
                                                                }
                                                            });
                                                        }
                                                    };
                                                    int i33 = i32;
                                                    iArr4[i33] = connectionsManager.sendRequest(tL_channels_getParticipant, requestDelegate);
                                                    nn1Var2 = nn1Var;
                                                    size2 = size2;
                                                    iArr = iArr4;
                                                    iArr2 = iArr3;
                                                    i32 = i33 + 1;
                                                    i17 = i17;
                                                    arrayList4 = arrayList5;
                                                }
                                                ul.f3(new hc7((Object) wdVarArr, (Object) iArr, i17, (Object) nn1Var, (Object) eVar, (byte) 3), 1000L);
                                                return;
                                            }
                                            i5 = i17;
                                            if (i31 <= 0 || !z5) {
                                                z14 = false;
                                            } else {
                                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                                ni2 ni2Var4 = new ni2(1, nvbVar, parentActivity);
                                                ni2Var4.setBackgroundDrawable(svb.M0(false));
                                                ni2Var4.e(fg6.M0(2131751484, null), "", false, false, false);
                                                ni2Var4.setPadding(fg6.a0 ? ul.M(16.0f) : ul.M(8.0f), 0, fg6.a0 ? ul.M(8.0f) : ul.M(16.0f), 0);
                                                frameLayout2.addView(ni2Var4, n0f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                                                ni2Var4.setOnClickListener(new re(zArr, (byte) 3));
                                                alertDialog$Builder2.n(frameLayout2);
                                                wdVar3.H = (byte) 9;
                                                z14 = true;
                                            }
                                            wdVar = wdVar3;
                                            z10 = z14;
                                            i6 = i31;
                                            z9 = false;
                                        }
                                        wd wdVar5 = wdVar;
                                        int i34 = i6;
                                        final long j4 = j2;
                                        int i35 = size;
                                        boolean z22 = z2;
                                        z12 = z;
                                        final int i36 = i5;
                                        final byte b4 = 1;
                                        td tdVar = new td() { // from class: qh
                                            /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                            /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                            /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                            /* JADX WARN: Type inference failed for: r3v13 */
                                            /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                            /* JADX WARN: Type inference failed for: r3v15 */
                                            @Override // td
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final void r(wd wdVar6, int i37) {
                                                SparseArray[] sparseArrayArr2;
                                                ArrayList arrayList6;
                                                int i38;
                                                long j5;
                                                char c;
                                                ArrayList arrayList7;
                                                ?? r3;
                                                ArrayList arrayList8;
                                                long j6;
                                                int i39;
                                                int size3;
                                                int i40;
                                                long j7;
                                                TLRPC.Peer peer;
                                                long j8;
                                                boolean z23 = z12;
                                                int i41 = i36;
                                                long e = z23 ? uic.h(i41).e() : j4;
                                                k97 k97Var7 = k97Var;
                                                TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                                long j9 = j;
                                                int i42 = i;
                                                boolean[] zArr2 = zArr;
                                                int i43 = i2;
                                                ArrayList arrayList9 = null;
                                                if (k97Var7 != null) {
                                                    ArrayList arrayList10 = new ArrayList();
                                                    ArrayList arrayList11 = new ArrayList();
                                                    f97 f97Var2 = f97Var;
                                                    if (f97Var2 != null) {
                                                        ArrayList arrayList12 = f97Var2.d;
                                                        c = 0;
                                                        int i44 = 0;
                                                        while (i44 < arrayList12.size()) {
                                                            k97 k97Var8 = (k97) arrayList12.get(i44);
                                                            int i45 = i41;
                                                            if (k97.d3(k97Var8.k)) {
                                                                arrayList10.add(k97Var8);
                                                            } else {
                                                                arrayList11.add(Integer.valueOf(k97Var8.f1()));
                                                                if (encryptedChat2 != null) {
                                                                    j8 = e;
                                                                    if (k97Var8.k.random_id != 0 && k97Var8.D != 10) {
                                                                        if (arrayList9 == null) {
                                                                            arrayList9 = new ArrayList();
                                                                        }
                                                                        ArrayList arrayList13 = arrayList9;
                                                                        arrayList13.add(Long.valueOf(k97Var8.k.random_id));
                                                                        arrayList9 = arrayList13;
                                                                    }
                                                                    i44++;
                                                                    e = j8;
                                                                    i41 = i45;
                                                                }
                                                            }
                                                            j8 = e;
                                                            i44++;
                                                            e = j8;
                                                            i41 = i45;
                                                        }
                                                        i38 = i41;
                                                        j5 = e;
                                                    } else {
                                                        i38 = i41;
                                                        j5 = e;
                                                        c = 0;
                                                        if (k97.d3(k97Var7.k)) {
                                                            arrayList10.add(k97Var7);
                                                        } else {
                                                            arrayList11.add(Integer.valueOf(k97Var7.f1()));
                                                            if (encryptedChat2 != null && k97Var7.k.random_id != 0 && k97Var7.D != 10) {
                                                                ArrayList arrayList14 = new ArrayList();
                                                                arrayList14.add(Long.valueOf(k97Var7.k.random_id));
                                                                arrayList7 = arrayList14;
                                                                long j10 = (j9 == 0 && (peer = k97Var7.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j5;
                                                                if (arrayList11.isEmpty()) {
                                                                    r3 = c;
                                                                    arrayList8 = arrayList10;
                                                                    j6 = j10;
                                                                    i39 = 1;
                                                                    qh7.s1(i38).X(arrayList11, arrayList7, encryptedChat2, j6, i42, zArr2[c], i43);
                                                                } else {
                                                                    r3 = c;
                                                                    arrayList8 = arrayList10;
                                                                    j6 = j10;
                                                                    i39 = 1;
                                                                }
                                                                size3 = arrayList8.size();
                                                                i40 = r3;
                                                                while (i40 < size3) {
                                                                    Object obj = arrayList8.get(i40);
                                                                    i40++;
                                                                    k97 k97Var9 = (k97) obj;
                                                                    qh7 s1 = qh7.s1(i38);
                                                                    ArrayList arrayList15 = new ArrayList();
                                                                    arrayList15.add(Integer.valueOf(k97Var9.f1()));
                                                                    if (j6 == 0 || !ai3.y(j6)) {
                                                                        j7 = 0;
                                                                    } else {
                                                                        TLRPC.Chat M02 = s1.M0(Long.valueOf(-j6));
                                                                        j7 = se2.T(M02) ? M02.id : 0L;
                                                                    }
                                                                    s1.t3(arrayList15, j6);
                                                                    gk7 messagesStorage = s1.getMessagesStorage();
                                                                    int Q0 = k97Var9.Q0();
                                                                    messagesStorage.getClass();
                                                                    qm6 qm6Var = new qm6(i39);
                                                                    ArrayList arrayList16 = new ArrayList(i39);
                                                                    arrayList16.add(Integer.valueOf(Q0));
                                                                    qm6Var.k(j6, arrayList16);
                                                                    messagesStorage.J(new we7((Object) messagesStorage, (Object) qm6Var, (boolean) r3, (byte) 2));
                                                                    s1.getMessagesStorage().Q0(j6, arrayList15, true, true, k97.d5(k97Var9.k) ? 9 : r3, i42);
                                                                    s1.getMessagesStorage().U1(j6, j7, arrayList15, null);
                                                                    yt7 notificationCenter = s1.getNotificationCenter();
                                                                    Long valueOf = Long.valueOf(j7);
                                                                    Integer valueOf2 = Integer.valueOf((int) r3);
                                                                    Object[] objArr = new Object[6];
                                                                    objArr[r3] = arrayList15;
                                                                    objArr[i39] = valueOf;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    objArr[2] = bool;
                                                                    objArr[3] = bool;
                                                                    objArr[4] = bool;
                                                                    objArr[5] = valueOf2;
                                                                    notificationCenter.k(yt7.v, objArr);
                                                                    if (!k97.d5(k97Var9.k) || k97Var9.b5()) {
                                                                        TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                        tL_deleteMessage.peer = s1.j1(k97.B0(k97Var9.k));
                                                                        TLRPC.Message message6 = k97Var9.k;
                                                                        tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                        tL_deleteMessage.id = k97Var9.Q0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new sq0(r3));
                                                                    } else {
                                                                        TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                        tL_deleteWelcomeMessage.peer = s1.j1(k97.B0(k97Var9.k));
                                                                        tL_deleteWelcomeMessage.id = k97Var9.Q0();
                                                                        s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new sq0(r3));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    arrayList7 = arrayList9;
                                                    if (j9 == 0) {
                                                    }
                                                    if (arrayList11.isEmpty()) {
                                                    }
                                                    size3 = arrayList8.size();
                                                    i40 = r3;
                                                    while (i40 < size3) {
                                                    }
                                                } else {
                                                    long j11 = e;
                                                    int i46 = 0;
                                                    int i47 = 1;
                                                    while (i47 >= 0) {
                                                        ArrayList arrayList17 = new ArrayList();
                                                        int i48 = i46;
                                                        while (true) {
                                                            sparseArrayArr2 = sparseArrayArr;
                                                            if (i48 >= sparseArrayArr2[i47].size()) {
                                                                break;
                                                            }
                                                            arrayList17.add(Integer.valueOf(sparseArrayArr2[i47].keyAt(i48)));
                                                            i48++;
                                                        }
                                                        if (encryptedChat2 != null) {
                                                            arrayList6 = new ArrayList();
                                                            int i49 = i46;
                                                            while (i49 < sparseArrayArr2[i47].size()) {
                                                                k97 k97Var10 = (k97) sparseArrayArr2[i47].valueAt(i49);
                                                                int i50 = i46;
                                                                long j12 = k97Var10.k.random_id;
                                                                if (j12 != 0 && k97Var10.D != 10) {
                                                                    arrayList6.add(Long.valueOf(j12));
                                                                }
                                                                i49++;
                                                                i46 = i50;
                                                            }
                                                        } else {
                                                            arrayList6 = null;
                                                        }
                                                        int i51 = i46;
                                                        qh7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                        sparseArrayArr2[i47].clear();
                                                        i47--;
                                                        i46 = i51;
                                                    }
                                                }
                                                runnable.run();
                                            }
                                        };
                                        if (z12) {
                                            wdVar2 = wdVar5;
                                            str2 = null;
                                            if (i35 == 1) {
                                                wdVar2.S = fg6.M0(2131751454, null);
                                            } else {
                                                wdVar2.S = fg6.a0(null, null, 2131751477, fg6.G(i35, "messages", new Object[0]));
                                            }
                                        } else if (i35 == 1) {
                                            str2 = null;
                                            wdVar2 = wdVar5;
                                            wdVar2.S = fg6.M0(2131743433, null);
                                        } else {
                                            wdVar2 = wdVar5;
                                            str2 = null;
                                            wdVar2.S = fg6.a0(null, null, 2131743434, fg6.G(i35, "messages", new Object[0]));
                                        }
                                        if (z12) {
                                            if (chat == null || !z9) {
                                                if (!z10 || z8 || i34 == i35) {
                                                    if (chat == null || !chat.megagroup || z15) {
                                                        if (i35 == 1) {
                                                            wdVar2.U = fg6.M0(2131754078, null);
                                                        } else {
                                                            wdVar2.U = fg6.M0(2131754086, null);
                                                        }
                                                    } else if (i35 == 1) {
                                                        wdVar2.U = fg6.M0((k97Var == null || !k97.d3(k97Var.k)) ? 2131754077 : 2131754078, null);
                                                    } else {
                                                        wdVar2.U = fg6.M0(2131754085, null);
                                                    }
                                                } else if (chat != null) {
                                                    wdVar2.U = fg6.a0("DeleteMessagesTextGroup", null, 2131751479, fg6.G(i34, "messages", new Object[0]));
                                                } else {
                                                    wdVar2.U = ul.U2(fg6.a0("DeleteMessagesText", null, 2131751480, fg6.G(i34, "messages", new Object[0]), ijc.k(user, true)));
                                                }
                                            } else if (z10 && i34 != i35) {
                                                wdVar2.U = fg6.a0(null, null, 2131751478, fg6.G(i34, "messages", new Object[0]));
                                            } else if (i35 == 1) {
                                                wdVar2.U = fg6.M0(2131754078, null);
                                            } else {
                                                wdVar2.U = fg6.M0(2131754086, null);
                                            }
                                        } else if (i35 == 1) {
                                            wdVar2.U = fg6.M0(2131754048, str2);
                                        } else {
                                            wdVar2.U = fg6.M0(2131754049, str2);
                                        }
                                        if (k97Var == null) {
                                            z13 = k97Var.v3() && !k97.m3(k97Var.k);
                                            if (z13) {
                                                long j5 = ((TLRPC.TL_messageMediaGiveaway) k97Var.k.media).until_date * 1000;
                                                str3 = fg6.D0().t0().format(new Date(j5));
                                                z13 = System.currentTimeMillis() < j5;
                                            }
                                            str3 = null;
                                        } else if (i35 == 1) {
                                            boolean z23 = false;
                                            str3 = null;
                                            for (int i37 = 1; i37 >= 0; i37--) {
                                                for (int i38 = 0; i38 < sparseArrayArr[i37].size(); i38++) {
                                                    k97 k97Var7 = (k97) sparseArrayArr[i37].valueAt(i38);
                                                    boolean z24 = k97Var7.v3() && !k97.m3(k97Var7.k);
                                                    if (z24) {
                                                        long j6 = ((TLRPC.TL_messageMediaGiveaway) k97Var7.k.media).until_date * 1000;
                                                        str3 = fg6.D0().t0().format(new Date(j6));
                                                        z23 = System.currentTimeMillis() < j6;
                                                    } else {
                                                        z23 = z24;
                                                    }
                                                }
                                            }
                                            z13 = z23;
                                        } else {
                                            z13 = false;
                                            str3 = null;
                                        }
                                        TimeUnit timeUnit = TimeUnit.HOURS;
                                        if (z6) {
                                            AlertDialog$Builder alertDialog$Builder4 = alertDialog$Builder2;
                                            r8 = 0;
                                            r8 = 0;
                                            r8 = 0;
                                            if (z22) {
                                                int g = (int) qh7.s1(i36).n4.h.g(timeUnit);
                                                wdVar2.S = fg6.M0(2131743929, null);
                                                wdVar2.U = ul.U2(fg6.a0(null, null, 2131743928, Integer.valueOf(g)));
                                                alertDialog$Builder4.j(fg6.M0(2131743931, null), tdVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else if (!z13 || z12) {
                                                alertDialog$Builder4.j(fg6.M0(z12 ? 2131745996 : 2131751556, null), tdVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            } else {
                                                wdVar2.S = fg6.M0(2131753465, null);
                                                wdVar2.U = ul.U2(fg6.a0(null, null, 2131753466, str3));
                                                alertDialog$Builder4.h(fg6.M0(2131751556, null), tdVar);
                                                alertDialog$Builder = alertDialog$Builder4;
                                            }
                                        } else {
                                            int g2 = (int) qh7.s1(i36).n4.h.g(timeUnit);
                                            r8 = 0;
                                            wdVar2.S = fg6.M0(2131743932, null);
                                            wdVar2.U = ul.U2(fg6.a0(null, null, 2131743930, Integer.valueOf(g2)));
                                            AlertDialog$Builder alertDialog$Builder5 = alertDialog$Builder2;
                                            alertDialog$Builder5.j(fg6.M0(2131743931, null), tdVar);
                                            alertDialog$Builder = alertDialog$Builder5;
                                        }
                                        alertDialog$Builder.g(fg6.M0(2131752563, r8), r8);
                                        wdVar2.O = new DialogInterface.OnDismissListener() { // from class: oh
                                            @Override // android.content.DialogInterface.OnDismissListener
                                            public final void onDismiss(DialogInterface dialogInterface) {
                                                byte b22 = b4;
                                                nn1 nn1Var22 = nn1Var;
                                                switch (b22) {
                                                    case 0:
                                                        nn1Var22.run();
                                                        break;
                                                    case 1:
                                                        if (nn1Var22 != null) {
                                                            nn1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (nn1Var22 != null) {
                                                            nn1Var22.run();
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        };
                                        eVar.showDialog(wdVar2);
                                        textView = (TextView) wdVar2.f(-1);
                                        if (textView != null) {
                                            qwb.X(textView, svb.q7, r8);
                                        }
                                        textView2 = (TextView) wdVar2.f(-3);
                                        if (textView2 == null) {
                                            wdVar2.u0.setPadding(ul.M(12.0f), ul.M(0.0f), ul.M(8.0f), ul.M(12.0f));
                                            ((ViewGroup.MarginLayoutParams) wdVar2.u0.getLayoutParams()).topMargin = ul.M(-8.0f);
                                            qwb.X(textView2, svb.q7, null);
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    z7 = z20;
                                }
                                z8 = false;
                                if (chat != null) {
                                }
                                i5 = i17;
                                if (z15) {
                                }
                                wdVar = wdVar3;
                                i6 = 0;
                                z9 = false;
                                z10 = false;
                                wd wdVar52 = wdVar;
                                int i342 = i6;
                                final long j42 = j2;
                                int i352 = size;
                                boolean z222 = z2;
                                z12 = z;
                                final int i362 = i5;
                                final byte b42 = 1;
                                td tdVar2 = new td() { // from class: qh
                                    /* JADX WARN: Removed duplicated region for block: B:41:0x00ef  */
                                    /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
                                    /* JADX WARN: Removed duplicated region for block: B:78:0x0101  */
                                    /* JADX WARN: Type inference failed for: r3v13 */
                                    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, byte, int] */
                                    /* JADX WARN: Type inference failed for: r3v15 */
                                    @Override // td
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void r(wd wdVar6, int i372) {
                                        SparseArray[] sparseArrayArr2;
                                        ArrayList arrayList6;
                                        int i382;
                                        long j52;
                                        char c;
                                        ArrayList arrayList7;
                                        ?? r3;
                                        ArrayList arrayList8;
                                        long j62;
                                        int i39;
                                        int size3;
                                        int i40;
                                        long j7;
                                        TLRPC.Peer peer;
                                        long j8;
                                        boolean z232 = z12;
                                        int i41 = i362;
                                        long e = z232 ? uic.h(i41).e() : j42;
                                        k97 k97Var72 = k97Var;
                                        TLRPC.EncryptedChat encryptedChat2 = encryptedChat;
                                        long j9 = j;
                                        int i42 = i;
                                        boolean[] zArr2 = zArr;
                                        int i43 = i2;
                                        ArrayList arrayList9 = null;
                                        if (k97Var72 != null) {
                                            ArrayList arrayList10 = new ArrayList();
                                            ArrayList arrayList11 = new ArrayList();
                                            f97 f97Var2 = f97Var;
                                            if (f97Var2 != null) {
                                                ArrayList arrayList12 = f97Var2.d;
                                                c = 0;
                                                int i44 = 0;
                                                while (i44 < arrayList12.size()) {
                                                    k97 k97Var8 = (k97) arrayList12.get(i44);
                                                    int i45 = i41;
                                                    if (k97.d3(k97Var8.k)) {
                                                        arrayList10.add(k97Var8);
                                                    } else {
                                                        arrayList11.add(Integer.valueOf(k97Var8.f1()));
                                                        if (encryptedChat2 != null) {
                                                            j8 = e;
                                                            if (k97Var8.k.random_id != 0 && k97Var8.D != 10) {
                                                                if (arrayList9 == null) {
                                                                    arrayList9 = new ArrayList();
                                                                }
                                                                ArrayList arrayList13 = arrayList9;
                                                                arrayList13.add(Long.valueOf(k97Var8.k.random_id));
                                                                arrayList9 = arrayList13;
                                                            }
                                                            i44++;
                                                            e = j8;
                                                            i41 = i45;
                                                        }
                                                    }
                                                    j8 = e;
                                                    i44++;
                                                    e = j8;
                                                    i41 = i45;
                                                }
                                                i382 = i41;
                                                j52 = e;
                                            } else {
                                                i382 = i41;
                                                j52 = e;
                                                c = 0;
                                                if (k97.d3(k97Var72.k)) {
                                                    arrayList10.add(k97Var72);
                                                } else {
                                                    arrayList11.add(Integer.valueOf(k97Var72.f1()));
                                                    if (encryptedChat2 != null && k97Var72.k.random_id != 0 && k97Var72.D != 10) {
                                                        ArrayList arrayList14 = new ArrayList();
                                                        arrayList14.add(Long.valueOf(k97Var72.k.random_id));
                                                        arrayList7 = arrayList14;
                                                        long j10 = (j9 == 0 && (peer = k97Var72.k.peer_id) != null && peer.chat_id == (-j9)) ? j9 : j52;
                                                        if (arrayList11.isEmpty()) {
                                                            r3 = c;
                                                            arrayList8 = arrayList10;
                                                            j62 = j10;
                                                            i39 = 1;
                                                            qh7.s1(i382).X(arrayList11, arrayList7, encryptedChat2, j62, i42, zArr2[c], i43);
                                                        } else {
                                                            r3 = c;
                                                            arrayList8 = arrayList10;
                                                            j62 = j10;
                                                            i39 = 1;
                                                        }
                                                        size3 = arrayList8.size();
                                                        i40 = r3;
                                                        while (i40 < size3) {
                                                            Object obj = arrayList8.get(i40);
                                                            i40++;
                                                            k97 k97Var9 = (k97) obj;
                                                            qh7 s1 = qh7.s1(i382);
                                                            ArrayList arrayList15 = new ArrayList();
                                                            arrayList15.add(Integer.valueOf(k97Var9.f1()));
                                                            if (j62 == 0 || !ai3.y(j62)) {
                                                                j7 = 0;
                                                            } else {
                                                                TLRPC.Chat M02 = s1.M0(Long.valueOf(-j62));
                                                                j7 = se2.T(M02) ? M02.id : 0L;
                                                            }
                                                            s1.t3(arrayList15, j62);
                                                            gk7 messagesStorage = s1.getMessagesStorage();
                                                            int Q0 = k97Var9.Q0();
                                                            messagesStorage.getClass();
                                                            qm6 qm6Var = new qm6(i39);
                                                            ArrayList arrayList16 = new ArrayList(i39);
                                                            arrayList16.add(Integer.valueOf(Q0));
                                                            qm6Var.k(j62, arrayList16);
                                                            messagesStorage.J(new we7((Object) messagesStorage, (Object) qm6Var, (boolean) r3, (byte) 2));
                                                            s1.getMessagesStorage().Q0(j62, arrayList15, true, true, k97.d5(k97Var9.k) ? 9 : r3, i42);
                                                            s1.getMessagesStorage().U1(j62, j7, arrayList15, null);
                                                            yt7 notificationCenter = s1.getNotificationCenter();
                                                            Long valueOf = Long.valueOf(j7);
                                                            Integer valueOf2 = Integer.valueOf((int) r3);
                                                            Object[] objArr = new Object[6];
                                                            objArr[r3] = arrayList15;
                                                            objArr[i39] = valueOf;
                                                            Boolean bool = Boolean.FALSE;
                                                            objArr[2] = bool;
                                                            objArr[3] = bool;
                                                            objArr[4] = bool;
                                                            objArr[5] = valueOf2;
                                                            notificationCenter.k(yt7.v, objArr);
                                                            if (!k97.d5(k97Var9.k) || k97Var9.b5()) {
                                                                TL_ephemeral.TL_deleteMessage tL_deleteMessage = new TL_ephemeral.TL_deleteMessage();
                                                                tL_deleteMessage.peer = s1.j1(k97.B0(k97Var9.k));
                                                                TLRPC.Message message6 = k97Var9.k;
                                                                tL_deleteMessage.receiver_id = s1.o1(message6 != null ? message6.ephemeralReceiverBotId : 0L);
                                                                tL_deleteMessage.id = k97Var9.Q0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteMessage, new sq0(r3));
                                                            } else {
                                                                TL_ephemeral.TL_deleteWelcomeMessage tL_deleteWelcomeMessage = new TL_ephemeral.TL_deleteWelcomeMessage();
                                                                tL_deleteWelcomeMessage.peer = s1.j1(k97.B0(k97Var9.k));
                                                                tL_deleteWelcomeMessage.id = k97Var9.Q0();
                                                                s1.getConnectionsManager().sendRequestTyped(tL_deleteWelcomeMessage, new sq0(r3));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            arrayList7 = arrayList9;
                                            if (j9 == 0) {
                                            }
                                            if (arrayList11.isEmpty()) {
                                            }
                                            size3 = arrayList8.size();
                                            i40 = r3;
                                            while (i40 < size3) {
                                            }
                                        } else {
                                            long j11 = e;
                                            int i46 = 0;
                                            int i47 = 1;
                                            while (i47 >= 0) {
                                                ArrayList arrayList17 = new ArrayList();
                                                int i48 = i46;
                                                while (true) {
                                                    sparseArrayArr2 = sparseArrayArr;
                                                    if (i48 >= sparseArrayArr2[i47].size()) {
                                                        break;
                                                    }
                                                    arrayList17.add(Integer.valueOf(sparseArrayArr2[i47].keyAt(i48)));
                                                    i48++;
                                                }
                                                if (encryptedChat2 != null) {
                                                    arrayList6 = new ArrayList();
                                                    int i49 = i46;
                                                    while (i49 < sparseArrayArr2[i47].size()) {
                                                        k97 k97Var10 = (k97) sparseArrayArr2[i47].valueAt(i49);
                                                        int i50 = i46;
                                                        long j12 = k97Var10.k.random_id;
                                                        if (j12 != 0 && k97Var10.D != 10) {
                                                            arrayList6.add(Long.valueOf(j12));
                                                        }
                                                        i49++;
                                                        i46 = i50;
                                                    }
                                                } else {
                                                    arrayList6 = null;
                                                }
                                                int i51 = i46;
                                                qh7.s1(i41).X(arrayList17, arrayList6, encryptedChat2, (i47 != 1 || j9 == 0) ? j11 : j9, i42, zArr2[i51], i43);
                                                sparseArrayArr2[i47].clear();
                                                i47--;
                                                i46 = i51;
                                            }
                                        }
                                        runnable.run();
                                    }
                                };
                                if (z12) {
                                }
                                if (z12) {
                                }
                                if (k97Var == null) {
                                }
                                TimeUnit timeUnit2 = TimeUnit.HOURS;
                                if (z6) {
                                }
                                alertDialog$Builder.g(fg6.M0(2131752563, r8), r8);
                                wdVar2.O = new DialogInterface.OnDismissListener() { // from class: oh
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public final void onDismiss(DialogInterface dialogInterface) {
                                        byte b22 = b42;
                                        nn1 nn1Var22 = nn1Var;
                                        switch (b22) {
                                            case 0:
                                                nn1Var22.run();
                                                break;
                                            case 1:
                                                if (nn1Var22 != null) {
                                                    nn1Var22.run();
                                                    break;
                                                }
                                                break;
                                            default:
                                                if (nn1Var22 != null) {
                                                    nn1Var22.run();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                eVar.showDialog(wdVar2);
                                textView = (TextView) wdVar2.f(-1);
                                if (textView != null) {
                                }
                                textView2 = (TextView) wdVar2.f(-3);
                                if (textView2 == null) {
                                }
                            }

                            public static wd z(LaunchActivity launchActivity) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                                String M0 = fg6.M0(2131748461, null);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = M0;
                                wdVar.U = fg6.M0(2131748462, null);
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                alertDialog$Builder.j(fg6.M0(2131748464, null), new de(launchActivity, (byte) 2));
                                return wdVar;
                            }
                        }
