// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.StringTokenizer;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z62 extends h42 {
    public byte M;
    public final n62 N;
    public final n62 O;
    public final r62 P;
    public final r62 Q;
    public final fm4 R;
    public final y62 S;
    public final v52 T;
    public final u4b U;
    public final u4b V;
    public final gq4 W;
    public AnimatorSet a0;
    public final it4 b0;
    public boolean c0;
    public final m62 d0;
    public float e0;
    public boolean f0;
    public File g0;
    public boolean h0;
    public p62 i0;
    public final HashMap j0;
    public final ArrayList k0;
    public final HashMap l0;
    public boolean m0;
    public int n0;
    public boolean o0;
    public final boolean p0;
    public boolean q0;
    public int r0;
    public int s0;
    public boolean t0;
    public boolean u0;
    public final tl v0;
    public ValueAnimator w0;
    public boolean x0;

    public z62(int i, t42 t42Var, krd krdVar, Context context) {
        super(t42Var, krdVar, context);
        Cursor cursor;
        final byte b = 0;
        this.h0 = false;
        this.j0 = new HashMap();
        this.k0 = new ArrayList();
        this.l0 = new HashMap();
        this.n0 = -1;
        this.r0 = -1;
        byte b2 = 3;
        this.v0 = new tl(this, b2);
        r62 r62Var = new r62(this, context);
        this.P = r62Var;
        final byte b3 = 1;
        this.p0 = i == 1;
        byte b4 = 2;
        boolean z = i == 2;
        this.u0 = z;
        this.t0 = pxa.I0;
        try {
            if (z) {
                try {
                    Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "duration", "_size", "mime_type"}, "is_music != 0", null, "date_added DESC");
                    while (query.moveToNext()) {
                        try {
                            File file = new File(query.getString(1));
                            long j = query.getLong(2);
                            long j2 = query.getLong(b2);
                            String string = query.getString(4);
                            cursor = query;
                            if (j <= kq7.w1(mfe.w0).r4.j1.f() * 1000) {
                                try {
                                    if (j2 <= kq7.w1(mfe.w0).r4.i1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        s62 s62Var = new s62();
                                        s62Var.b = file.getName();
                                        s62Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        s62Var.d = split.length > 1 ? split[split.length - 1] : "?";
                                        s62Var.c = an.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            s62Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.P.h).add(s62Var);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    Throwable th2 = th;
                                    if (cursor == null) {
                                        throw th2;
                                    }
                                    try {
                                        cursor.close();
                                        throw th2;
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                        throw th2;
                                    }
                                }
                            }
                            query = cursor;
                            b2 = 3;
                        } catch (Throwable th4) {
                            th = th4;
                            cursor = query;
                        }
                    }
                    query.close();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) r62Var.h, new j62(this, (byte) 1));
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
        this.q0 = false;
        if (!this.h0) {
            this.h0 = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
            intentFilter.addAction("android.intent.action.MEDIA_CHECKING");
            intentFilter.addAction("android.intent.action.MEDIA_EJECT");
            intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
            intentFilter.addAction("android.intent.action.MEDIA_NOFS");
            intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
            intentFilter.addAction("android.intent.action.MEDIA_SHARED");
            intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTABLE");
            intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
            intentFilter.addDataScheme("file");
            if (Build.VERSION.SDK_INT >= 33) {
                a.b.registerReceiver(this.v0, intentFilter, 4);
            } else {
                a.b.registerReceiver(this.v0, intentFilter);
            }
        }
        t4b E = this.d.k2.E();
        u4b a = E.a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new h40(this, b4);
        this.U = a;
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        a.setContentDescription(qo6.M0(2131745398, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = ord.d5;
        qsd.X(searchField, i2, krdVar);
        qsd.v(searchField, i2, krdVar);
        qsd.D(searchField, ord.Ge, krdVar);
        u4b a2 = E.a(6, this.t0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        this.V = a2;
        a2.setContentDescription(qo6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        it4 it4Var = new it4(context, krdVar);
        this.b0 = it4Var;
        addView(it4Var);
        m62 m62Var = new m62(this, context, it4Var, krdVar);
        this.d0 = m62Var;
        addView(m62Var, tzg.c(-1.0f, -1));
        m62Var.setVisibility(8);
        m62Var.setOnTouchListener(new nde((byte) 1));
        n62 n62Var = new n62(this, context, krdVar, (byte) 0);
        this.O = n62Var;
        n62Var.setSectionsType(2);
        n62Var.setVerticalScrollBarEnabled(false);
        fm4 fm4Var = new fm4(an.M(56.0f), 0, n62Var);
        this.R = fm4Var;
        n62Var.setLayoutManager(fm4Var);
        n62Var.setClipToPadding(false);
        r62 r62Var2 = new r62(this, context);
        this.Q = r62Var2;
        n62Var.setAdapter(r62Var2);
        addView(n62Var, tzg.c(-1.0f, -1));
        n62Var.setVisibility(8);
        n62 n62Var2 = new n62(this, context, krdVar, (byte) 1);
        this.N = n62Var2;
        n62Var2.z1();
        setBlur3Capture(n62Var2);
        this.r = true;
        this.n = true;
        n62Var2.setSectionsType(2);
        n62Var2.setVerticalScrollBarEnabled(false);
        v52 v52Var = new v52(this, an.M(56.0f) + this.d.W.c, n62Var2, b3);
        this.T = v52Var;
        n62Var2.setLayoutManager(v52Var);
        n62Var2.setClipToPadding(false);
        n62Var2.setAdapter(this.P);
        addView(n62Var2, tzg.c(-1.0f, -1));
        this.S = new y62(this, context);
        n62Var2.setOnScrollListener(new x(this, (byte) 21));
        n62Var2.setOnItemClickListener(new co9(this) { // from class: i62
            public final /* synthetic */ z62 b;

            {
                this.b = this;
            }

            @Override // co9
            public final void e(int i3, View view) {
                byte b5 = b;
                z62 z62Var = this.b;
                switch (b5) {
                    case 0:
                        z62Var.f0(i3, view);
                        break;
                    default:
                        gq4 gq4Var = z62Var.W;
                        gq4Var.P0(true);
                        y62 y62Var = z62Var.S;
                        ArrayList arrayList = gq4Var.i3;
                        eq4 eq4Var = arrayList.isEmpty() ? gq4.n3[i3] : (eq4) arrayList.get(i3);
                        t42 t42Var2 = y62Var.b0.d;
                        ArrayList arrayList2 = y62Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (eq4Var.b((eq4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(eq4Var);
                        t42Var2.k2.setSearchFilter(eq4Var);
                        t42Var2.k2.setSearchFieldText("");
                        y62Var.a0(null, null, true);
                        break;
                }
            }
        });
        n62Var2.setOnItemLongClickListener(new ue1((Object) this, (byte) 17));
        gq4 gq4Var = new gq4(context, krdVar);
        this.W = gq4Var;
        gq4Var.setOnItemClickListener(new co9(this) { // from class: i62
            public final /* synthetic */ z62 b;

            {
                this.b = this;
            }

            @Override // co9
            public final void e(int i3, View view) {
                byte b5 = b3;
                z62 z62Var = this.b;
                switch (b5) {
                    case 0:
                        z62Var.f0(i3, view);
                        break;
                    default:
                        gq4 gq4Var2 = z62Var.W;
                        gq4Var2.P0(true);
                        y62 y62Var = z62Var.S;
                        ArrayList arrayList = gq4Var2.i3;
                        eq4 eq4Var = arrayList.isEmpty() ? gq4.n3[i3] : (eq4) arrayList.get(i3);
                        t42 t42Var2 = y62Var.b0.d;
                        ArrayList arrayList2 = y62Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (eq4Var.b((eq4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(eq4Var);
                        t42Var2.k2.setSearchFilter(eq4Var);
                        t42Var2.k2.setSearchFieldText("");
                        y62Var.a0(null, null, true);
                        break;
                }
            }
        });
        qsd.h(ord.b5, krdVar, gq4Var);
        addView(gq4Var, tzg.e(-1, 44, 48));
        gq4Var.setTranslationY(-an.M(44.0f));
        gq4Var.setVisibility(4);
        h0();
        o0();
        m0();
    }

    private int getTopForScroll() {
        n62 n62Var = this.N;
        View childAt = n62Var.getChildAt(0);
        pp9 J = n62Var.J(childAt);
        int i = -n62Var.getPaddingTop();
        return (J == null || J.b() != 0) ? i : childAt.getTop() + i;
    }

    @Override // h42
    public final void A(boolean z) {
        this.x0 = z;
        this.V.setVisibility(z ? 0 : 8);
        if (z) {
            o0();
        } else {
            this.U.setVisibility(8);
        }
    }

    @Override // h42
    public final void I(int i) {
        if (i == 6) {
            pxa.I0 = !pxa.I0;
            SharedPreferences.Editor edit = kq7.g1().edit();
            edit.putBoolean("sortFilesByName", pxa.I0);
            edit.apply();
            this.t0 = pxa.I0;
            r62 r62Var = this.P;
            Collections.sort((ArrayList) r62Var.h, new j62(this, (byte) 1));
            if (this.g0 != null) {
                Collections.sort(r62Var.e, new j62(this, (byte) 0));
            }
            r62Var.f();
            this.V.setIcon(this.t0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        }
    }

    @Override // h42
    public final void L(int i, int i2) {
        int M;
        t42 t42Var = this.d;
        n4b n4bVar = t42Var.k2;
        c42 c42Var = t42Var.B2;
        boolean z = n4bVar.Q || c42Var.J() > an.M(20.0f);
        t42Var.M = !z;
        if (z || c42Var.J() > an.M(20.0f)) {
            M = an.M(56.0f);
        } else {
            M = (t42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - an.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        }
        this.N.y1(0, M + t42Var.W.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.W.getLayoutParams()).topMargin = t42Var.N0() + t42Var.W.c;
    }

    @Override // h42
    public final void M() {
        r62 r62Var = this.P;
        if (r62Var != null) {
            r62Var.f();
        }
        y62 y62Var = this.S;
        if (y62Var != null) {
            y62Var.f();
        }
    }

    @Override // h42
    public final void T(h42 h42Var) {
        this.j0.clear();
        this.l0.clear();
        this.S.V.clear();
        this.k0.clear();
        this.P.f.clear();
        h0();
        o0();
        m0();
        setHeaderTitle(qo6.M0(2131745213, null));
        this.T.g1(0, 0);
    }

    @Override // h42
    public final void V() {
        this.N.E0(0);
    }

    @Override // h42
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.j0.size();
        HashMap hashMap = this.l0;
        if ((size == 0 && hashMap.size() == 0) || this.i0 == null || this.c0) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((vh7) hashMap.get((gp4) it.next()));
        }
        final ArrayList arrayList2 = new ArrayList(this.k0);
        t42 t42Var = this.d;
        CharSequence[] charSequenceArr = {t42Var.j0().getText()};
        final ArrayList Z = q57.e0(t42Var.Q2).Z(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return dl.Y(t42Var.Q2, t42Var.k0(), t42Var.f0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new qhe() { // from class: h62
            @Override // qhe
            public final void a(Object obj) {
                z62 z62Var = z62.this;
                z62Var.c0 = true;
                z62Var.i0.m(arrayList2, charSequence, Z, arrayList, z, i, j, z2, ((Long) obj).longValue());
                z62Var.d.V(true);
            }
        }, 0L);
    }

    @Override // h42
    public final boolean Z() {
        return false;
    }

    public final void c0(File file) {
        File[] listFiles = file.listFiles();
        File k = hk4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
                } else if (!file2.equals(k)) {
                    s62 s62Var = new s62();
                    s62Var.b = file2.getName();
                    s62Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    s62Var.d = split.length > 1 ? split[split.length - 1] : "?";
                    s62Var.c = an.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        s62Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.P.h).add(s62Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(hk4.F(file));
        if (file.length() == 0 || mimeTypeFromExtension == null || !c4a.i.contains(mimeTypeFromExtension)) {
            new x51(this.d.b, null).u(qo6.a0("InvalidFormatError", null, 2131748823, new Object[0]), qo6.M0(2131751026, null), null).j();
            return false;
        }
        if (file.length() > kq7.w1(mfe.w0).r4.i1.f()) {
            new x51(this.d.b, null).u(qo6.a0("TooLargeError", null, 2131743490, new Object[0]), qo6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(kq7.w1(mfe.w0).r4.i1.f() / 1024)), null).j();
            return false;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception unused) {
            i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (i <= kq7.w1(mfe.w0).r4.j1.f() * 1000) {
            return true;
        }
        new x51(this.d.b, null).u(qo6.a0("TooLongError", null, 2131743489, new Object[0]), qo6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(kq7.w1(mfe.w0).r4.j1.f())), null).j();
        return false;
    }

    public final void f0(int i, View view) {
        Object O;
        int i2;
        to9 adapter = this.N.getAdapter();
        r62 r62Var = this.P;
        if (adapter == r62Var) {
            O = r62Var.E(i);
        } else {
            y62 y62Var = this.S;
            O = y62Var.O(y62Var.S(i), y62Var.Q(i));
        }
        if (!(O instanceof s62)) {
            i0(view, O);
            return;
        }
        s62 s62Var = (s62) O;
        File file = s62Var.f;
        boolean isExternalStorageManager = Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : false;
        byte b = 8;
        if (!a41.b && (((i2 = s62Var.a) == R.drawable.files_storage || i2 == R.drawable.files_internal) && !isExternalStorageManager)) {
            t42 t42Var = this.d;
            c42 c42Var = t42Var.B2;
            krd krdVar = t42Var.a;
            int i3 = t42Var.Q2;
            if (t42Var.O2 == null || t42Var.O0 - t42Var.P0 >= 0) {
                this.i0.D();
                return;
            } else if (kq7.w1(i3).T3() || kq7.w1(i3).r4.y1.f() <= t42Var.P0) {
                ayb.v(null, 2131743489, new x51(c42Var, krdVar), krdVar);
                return;
            } else {
                new x51(c42Var, krdVar).f(kq7.w1(i3).r4.y1.f(), new pt0(t42Var, b)).j();
                return;
            }
        }
        if (file != null) {
            if (!file.isDirectory()) {
                i0(view, s62Var);
                return;
            }
            q62 q62Var = new q62();
            View childAt = this.N.getChildAt(0);
            pp9 J = this.N.J(childAt);
            if (J != null) {
                J.b();
                childAt.getTop();
                q62Var.a = this.g0;
                q62Var.b = getHeaderTitle() != null ? getHeaderTitle().toString() : null;
                j0();
                this.P.f.add(q62Var);
                if (!g0(file)) {
                    this.P.f.remove(q62Var);
                    return;
                } else {
                    k0(1);
                    setHeaderTitle(s62Var.b);
                    return;
                }
            }
            return;
        }
        int i4 = s62Var.a;
        if (i4 == R.drawable.files_gallery) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            e eVar = this.d.n1;
            rx1 rx1Var = eVar instanceof rx1 ? (rx1) eVar : null;
            dr drVar = new dr((byte) 5);
            drVar.q(s35.n != null ? s35.n.d : null, new uz1(b));
            bq8 bq8Var = new bq8(0, (j17) drVar.f, hashMap, arrayList, 0, rx1Var != null, rx1Var, false);
            bq8Var.p0 = true;
            bq8Var.w0 = new ta7(this, hashMap, arrayList);
            bq8Var.s0(this.n0, false);
            e eVar2 = this.d.n1;
            if (eVar2 != null) {
                eVar2.presentFragment(bq8Var);
            } else {
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(bq8Var);
                }
            }
            this.d.V(true);
            return;
        }
        if (i4 == R.drawable.files_music) {
            p62 p62Var = this.i0;
            if (p62Var != null) {
                p62Var.Y();
                return;
            }
            return;
        }
        int topForScroll = getTopForScroll();
        j0();
        q62 q62Var2 = (q62) kl4.n(1, this.P.f);
        setHeaderTitle(q62Var2.b);
        File file2 = q62Var2.a;
        if (file2 != null) {
            g0(file2);
        } else {
            h0();
        }
        o0();
        this.T.g1(0, topForScroll);
        k0(2);
    }

    public final boolean g0(File file) {
        File file2;
        r62 r62Var;
        this.f0 = false;
        boolean canRead = file.canRead();
        n62 n62Var = this.N;
        String str = null;
        r62 r62Var2 = this.P;
        if (!canRead) {
            if ((!file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) && !file.getAbsolutePath().startsWith("/sdcard") && !file.getAbsolutePath().startsWith("/mnt/sdcard")) || Environment.getExternalStorageState().equals("mounted") || Environment.getExternalStorageState().equals("mounted_ro")) {
                l0(qo6.M0(2131754706, null));
                return false;
            }
            this.g0 = file;
            r62Var2.e.clear();
            Environment.getExternalStorageState();
            an.y(n62Var);
            this.m0 = true;
            r62Var2.f();
            return true;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                l0(qo6.M0(2131743328, null));
                return false;
            }
            this.g0 = file;
            ArrayList arrayList = r62Var2.e;
            ArrayList arrayList2 = r62Var2.f;
            ArrayList arrayList3 = r62Var2.e;
            arrayList.clear();
            File k = hk4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    r62Var = r62Var2;
                } else {
                    s62 s62Var = new s62();
                    s62Var.b = file3.getName();
                    s62Var.f = file3;
                    if (file3.isDirectory()) {
                        s62Var.a = R.drawable.files_folder;
                        s62Var.c = qo6.M0(2131750603, str);
                        r62Var = r62Var2;
                    } else {
                        this.f0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        s62Var.d = split.length > 1 ? split[split.length - 1] : "?";
                        r62Var = r62Var2;
                        s62Var.c = an.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            s62Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(s62Var);
                }
                i++;
                r62Var2 = r62Var;
                str = null;
            }
            r62 r62Var3 = r62Var2;
            s62 s62Var2 = new s62();
            s62Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((q62) w50.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    s62Var2.c = qo6.M0(2131750603, null);
                } else {
                    s62Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                s62Var2.c = qo6.M0(2131750603, null);
            }
            s62Var2.a = R.drawable.files_folder;
            s62Var2.f = file2;
            arrayList3.add(0, s62Var2);
            if (this.g0 != null) {
                Collections.sort(r62Var3.e, new j62(this, (byte) 0));
            }
            o0();
            an.y(n62Var);
            this.m0 = true;
            int topForScroll = getTopForScroll();
            r62Var3.f();
            this.T.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            l0(e.getLocalizedMessage());
            return false;
        }
    }

    @Override // h42
    public int getButtonsHideOffset() {
        return an.M(62.0f);
    }

    @Override // h42
    public int getCurrentItemTop() {
        n62 n62Var = this.N;
        if (n62Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = n62Var.getChildAt(0);
        yn9 yn9Var = (yn9) n62Var.J(childAt);
        int y = ((((int) childAt.getY()) - this.d.W.c) - an.M(4.0f)) - an.M(8.0f);
        if (y > 0 && yn9Var != null && yn9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || yn9Var == null || yn9Var.b() != 0) {
            y = i;
        }
        return an.M(13.0f) + y;
    }

    @Override // h42
    public int getFirstOffset() {
        return an.M(5.0f) + getListTopPadding();
    }

    @Override // h42
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // h42
    public int getSelectedItemsCount() {
        return this.l0.size() + this.j0.size();
    }

    @Override // h42
    public ArrayList<ssd> getThemeDescriptions() {
        ArrayList<ssd> arrayList = new ArrayList<>();
        arrayList.add(new ssd(this.U.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.d5));
        int i = ord.u5;
        n62 n62Var = this.N;
        arrayList.add(new ssd(n62Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(n62Var, 32, new Class[]{iva.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.V6));
        arrayList.add(new ssd(n62Var, 48, new Class[]{iva.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.U6));
        arrayList.add(new ssd(n62Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.c6));
        arrayList.add(new ssd(n62Var, 0, new Class[]{View.class}, ord.h0, (Drawable[]) null, (rsd) null, ord.X6));
        arrayList.add(new ssd(n62Var, 4, new Class[]{rxa.class}, new String[]{"nameTextView"}, (Drawable[]) null, (rsd) null, ord.A6));
        arrayList.add(new ssd(n62Var, 4, new Class[]{rxa.class}, new String[]{"dateTextView"}, (Drawable[]) null, (rsd) null, ord.u6));
        arrayList.add(new ssd(n62Var, TLObject.FLAG_13, new Class[]{rxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.c7));
        arrayList.add(new ssd(n62Var, TLObject.FLAG_14, new Class[]{rxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.e7));
        arrayList.add(new ssd(n62Var, 8, new Class[]{rxa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (rsd) null, ord.ij));
        arrayList.add(new ssd(n62Var, 40, new Class[]{rxa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (rsd) null, ord.jj));
        arrayList.add(new ssd(n62Var, 4, new Class[]{rxa.class}, new String[]{"extTextView"}, (Drawable[]) null, (rsd) null, ord.kj));
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0174, code lost:
    
        if (r4 == null) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0() {
        BufferedReader bufferedReader;
        t42 t42Var;
        int lastIndexOf;
        BufferedReader bufferedReader2 = null;
        this.g0 = null;
        this.f0 = false;
        this.P.e.clear();
        HashSet hashSet = new HashSet();
        if (Build.VERSION.SDK_INT >= 30) {
            Environment.isExternalStorageManager();
        }
        String path = Environment.getExternalStorageDirectory().getPath();
        String externalStorageState = Environment.getExternalStorageState();
        if (externalStorageState.equals("mounted") || externalStorageState.equals("mounted_ro")) {
            s62 s62Var = new s62();
            if (Environment.isExternalStorageRemovable()) {
                s62Var.b = qo6.M0(2131745402, null);
                s62Var.a = R.drawable.files_internal;
                s62Var.c = qo6.M0(2131750779, null);
            } else {
                s62Var.b = qo6.M0(2131748830, null);
                s62Var.a = R.drawable.files_storage;
                s62Var.c = qo6.M0(2131748832, null);
            }
            s62Var.f = Environment.getExternalStorageDirectory();
            this.P.e.add(s62Var);
            hashSet.add(path);
        }
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/mounts"));
        } catch (Exception e) {
            e = e;
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
            if (bufferedReader2 != null) {
            }
            throw th;
        }
        while (true) {
            try {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        if (readLine.contains("vfat") || readLine.contains("/mnt")) {
                            if (a41.a) {
                                mk4.b(readLine);
                            }
                            StringTokenizer stringTokenizer = new StringTokenizer(readLine, " ");
                            stringTokenizer.nextToken();
                            String nextToken = stringTokenizer.nextToken();
                            if (!hashSet.contains(nextToken) && readLine.contains("/dev/block/vold") && !readLine.contains("/mnt/secure") && !readLine.contains("/mnt/asec") && !readLine.contains("/mnt/obb") && !readLine.contains("/dev/mapper") && !readLine.contains("tmpfs")) {
                                if (!new File(nextToken).isDirectory() && (lastIndexOf = nextToken.lastIndexOf(47)) != -1) {
                                    String str = "/storage/" + nextToken.substring(lastIndexOf + 1);
                                    if (new File(str).isDirectory()) {
                                        nextToken = str;
                                    }
                                }
                                hashSet.add(nextToken);
                                try {
                                    s62 s62Var2 = new s62();
                                    if (nextToken.toLowerCase().contains("sd")) {
                                        s62Var2.b = qo6.M0(2131745402, null);
                                    } else {
                                        s62Var2.b = qo6.M0(2131750778, null);
                                    }
                                    s62Var2.c = qo6.M0(2131750779, null);
                                    s62Var2.a = R.drawable.files_internal;
                                    s62Var2.f = new File(nextToken);
                                    this.P.e.add(s62Var2);
                                } catch (Exception e2) {
                                    mk4.g(e2, true);
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    mk4.g(e, true);
                }
                try {
                    break;
                } catch (Exception e4) {
                    mk4.g(e4, true);
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception e5) {
                        mk4.g(e5, true);
                    }
                }
                throw th;
            }
        }
        bufferedReader.close();
        try {
            File file = new File(a.b.getExternalFilesDir(null), "Telegram");
            if (file.exists()) {
                s62 s62Var3 = new s62();
                s62Var3.b = "Telegram";
                s62Var3.c = qo6.M0(2131754194, null);
                s62Var3.a = R.drawable.files_folder;
                s62Var3.f = file;
                this.P.e.add(s62Var3);
            }
        } catch (Exception e6) {
            mk4.g(e6, true);
        }
        if (!this.u0 && ((t42Var = this.d) == null || !t42Var.L0)) {
            s62 s62Var4 = new s62();
            s62Var4.b = qo6.M0(2131750364, null);
            s62Var4.c = qo6.M0(2131750357, null);
            s62Var4.a = R.drawable.files_gallery;
            s62Var4.f = null;
            this.P.e.add(s62Var4);
        }
        if (this.p0) {
            s62 s62Var5 = new s62();
            s62Var5.b = qo6.M0(2131753905, null);
            s62Var5.c = qo6.M0(2131747949, null);
            s62Var5.a = R.drawable.files_music;
            s62Var5.f = null;
            this.P.e.add(s62Var5);
        }
        if (!((ArrayList) this.P.h).isEmpty()) {
            this.f0 = true;
        }
        an.y(this.N);
        this.m0 = true;
        this.P.f();
    }

    @Override // h42
    public final void i() {
        u4b u4bVar = this.U;
        if (u4bVar != null) {
            try {
                if (u4bVar.getSearchField() != null) {
                    u4bVar.getSearchField().setCursorColor(ord.u0(ord.d5, this.c));
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i0(View view, Object obj) {
        boolean z;
        boolean z2 = obj instanceof s62;
        ArrayList arrayList = this.k0;
        t42 t42Var = this.d;
        HashMap hashMap = this.j0;
        HashMap hashMap2 = this.l0;
        boolean z3 = false;
        if (!z2) {
            if (obj instanceof vh7) {
                vh7 vh7Var = (vh7) obj;
                gp4 gp4Var = new gp4(vh7Var.i1(), vh7.E0(vh7Var.k));
                if (hashMap2.containsKey(gp4Var)) {
                    hashMap2.remove(gp4Var);
                } else if (hashMap2.size() < 100) {
                    hashMap2.put(gp4Var, vh7Var);
                    z3 = true;
                }
                z = z3;
                if (t42Var.L0) {
                }
            }
            return false;
        }
        s62 s62Var = (s62) obj;
        File file = s62Var.f;
        if (file != null && !file.isDirectory()) {
            String absolutePath = s62Var.f.getAbsolutePath();
            if (hashMap.containsKey(absolutePath)) {
                hashMap.remove(absolutePath);
                arrayList.remove(absolutePath);
                z = false;
            } else {
                if (!s62Var.f.canRead()) {
                    l0(qo6.M0(2131754706, null));
                    return false;
                }
                if (this.o0 && s62Var.e == null) {
                    l0(qo6.a0("PassportUploadNotImage", null, 2131747015, new Object[0]));
                    return false;
                }
                if ((s62Var.f.length() > 2097152000 && !mfe.h(mfe.w0).p()) || s62Var.f.length() > 4194304000L) {
                    kh6 kh6Var = new kh6(6, mfe.w0, null, t42Var.b.getContext(), t42Var.n1);
                    kh6Var.H2 = true;
                    kh6Var.s1();
                    kh6Var.show();
                    return false;
                }
                if (this.n0 >= 0) {
                    int size = hashMap.size();
                    int i = this.n0;
                    if (size >= i) {
                        l0(qo6.a0("PassportUploadMaxReached", null, 2131747016, qo6.G(i, "Files", new Object[0])));
                        return false;
                    }
                }
                if ((!this.u0 || d0(s62Var.f)) && s62Var.f.length() != 0) {
                    boolean z4 = t42Var.f2;
                    hashMap.put(absolutePath, s62Var);
                    arrayList.add(absolutePath);
                    z = true;
                }
            }
            this.m0 = false;
            if (t42Var.L0) {
                if (view instanceof rxa) {
                    ((rxa) view).b(z, true);
                }
                t42Var.m1(z ? 1 : 2);
                return true;
            }
            if ((!hashMap.isEmpty() || !hashMap2.isEmpty()) && this.i0 != null && !this.c0) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = hashMap2.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((vh7) hashMap2.get((gp4) it.next()));
                }
                this.i0.m(new ArrayList(arrayList), null, null, arrayList2, false, 0, 0L, false, 0L);
            }
            return true;
        }
        return false;
    }

    @Override // h42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.d0);
        n62 n62Var = this.O;
        int indexOfChild = indexOfChild(n62Var);
        n62 n62Var2 = this.N;
        if (indexOfChild < indexOfChild(n62Var2)) {
            arrayList.add(n62Var);
            arrayList.add(n62Var2);
        } else {
            arrayList.add(n62Var2);
            arrayList.add(n62Var);
        }
    }

    public final void j0() {
        View m;
        r62 r62Var = this.Q;
        r62Var.f.clear();
        ArrayList arrayList = r62Var.f;
        r62 r62Var2 = this.P;
        arrayList.addAll(r62Var2.f);
        ArrayList arrayList2 = r62Var.e;
        arrayList2.clear();
        arrayList2.addAll(r62Var2.e);
        ArrayList arrayList3 = (ArrayList) r62Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) r62Var2.h);
        r62Var.f();
        n62 n62Var = this.O;
        n62Var.setVisibility(0);
        n62 n62Var2 = this.N;
        n62Var.setPadding(n62Var2.getPaddingLeft(), n62Var2.getPaddingTop(), n62Var2.getPaddingRight(), n62Var2.getPaddingBottom());
        v52 v52Var = this.T;
        int K0 = v52Var.K0();
        if (K0 < 0 || (m = v52Var.m(K0)) == null) {
            return;
        }
        this.R.g1(K0, m.getTop() - n62Var.getPaddingTop());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0(final int i) {
        n62 n62Var;
        final float M;
        ValueAnimator ofFloat;
        ValueAnimator valueAnimator = this.w0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.M = i;
        int i2 = 0;
        while (true) {
            int childCount = getChildCount();
            n62Var = this.N;
            if (i2 >= childCount) {
                i2 = 0;
                break;
            } else if (getChildAt(i2) == n62Var) {
                break;
            } else {
                i2++;
            }
        }
        n62 n62Var2 = this.O;
        if (i == 1) {
            M = an.M(150.0f);
            n62Var2.setAlpha(1.0f);
            n62Var2.setScaleX(1.0f);
            n62Var2.setScaleY(1.0f);
            n62Var2.setTranslationX(0.0f);
            removeView(n62Var2);
            addView(n62Var2, i2);
            n62Var2.setVisibility(0);
            n62Var.setTranslationX(M);
            n62Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.w0 = ofFloat;
        } else {
            M = an.M(150.0f);
            n62Var.setAlpha(0.0f);
            n62Var.setScaleX(0.95f);
            n62Var.setScaleY(0.95f);
            n62Var2.setScaleX(1.0f);
            n62Var2.setScaleY(1.0f);
            n62Var2.setTranslationX(0.0f);
            n62Var2.setAlpha(1.0f);
            removeView(n62Var2);
            addView(n62Var2, i2 + 1);
            n62Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: k62
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                z62 z62Var = z62.this;
                n62 n62Var3 = z62Var.N;
                n62 n62Var4 = z62Var.O;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    n62Var3.setTranslationX(f);
                    n62Var3.setAlpha(1.0f - floatValue);
                    n62Var3.invalidate();
                    n62Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    n62Var4.setScaleX(f2);
                    n62Var4.setScaleY(f2);
                    return;
                }
                n62Var4.setTranslationX(f);
                n62Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                n62Var4.invalidate();
                n62Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                n62Var3.setScaleX(f3);
                n62Var3.setScaleY(f3);
                n62Var4.invalidate();
            }
        });
        this.w0.addListener(new k01(this, (byte) 19));
        ValueAnimator valueAnimator2 = this.w0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.w0.setInterpolator(d93.f);
        this.w0.start();
    }

    public final void l0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = qo6.M0(R.string.AppName, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = str;
        w50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public final void m0() {
        to9 adapter = this.N.getAdapter();
        boolean z = true;
        y62 y62Var = this.S;
        if (adapter != y62Var ? this.P.b() != 1 : !(y62Var.s.isEmpty() && y62Var.T.isEmpty())) {
            z = false;
        }
        this.d0.setVisibility(z ? 0 : 8);
        n0();
    }

    public final void n0() {
        View childAt;
        m62 m62Var = this.d0;
        if (m62Var.getVisibility() != 0 || (childAt = this.N.getChildAt(0)) == null) {
            return;
        }
        float translationY = m62Var.getTranslationY();
        this.e0 = (childAt.getTop() + (m62Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        m62Var.setTranslationY(translationY);
    }

    public final void o0() {
        u4b u4bVar = this.U;
        if (u4bVar == null || u4bVar.w()) {
            return;
        }
        u4bVar.setVisibility((this.x0 && (this.f0 || this.P.f.isEmpty())) ? 0 : 8);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        n0();
    }

    @Override // h42
    public final int r() {
        return 1;
    }

    @Override // h42
    public final boolean s() {
        r62 r62Var = this.P;
        if (r62Var.f.size() <= 0) {
            return false;
        }
        j0();
        q62 q62Var = (q62) kl4.n(1, r62Var.f);
        setHeaderTitle(q62Var.b);
        int topForScroll = getTopForScroll();
        File file = q62Var.a;
        if (file != null) {
            g0(file);
        } else {
            h0();
        }
        o0();
        this.T.g1(0, topForScroll);
        k0(2);
        return true;
    }

    public void setCanSelectOnlyImageFiles(boolean z) {
        this.o0 = z;
    }

    public void setDelegate(p62 p62Var) {
        this.i0 = p62Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.n0 = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override // h42
    public final void w() {
        try {
            if (this.h0) {
                a.b.unregisterReceiver(this.v0);
                this.h0 = false;
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        this.d.k2.y(true);
        t4b E = this.d.k2.E();
        E.removeView(this.V);
        E.removeView(this.U);
    }
}
