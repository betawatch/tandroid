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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y62 extends g42 {
    public byte M;
    public final m62 N;
    public final m62 O;
    public final q62 P;
    public final q62 Q;
    public final em4 R;
    public final x62 S;
    public final u52 T;
    public final v3b U;
    public final v3b V;
    public final fq4 W;
    public AnimatorSet a0;
    public final ht4 b0;
    public boolean c0;
    public final l62 d0;
    public float e0;
    public boolean f0;
    public File g0;
    public boolean h0;
    public o62 i0;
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

    public y62(int i, s42 s42Var, bqd bqdVar, Context context) {
        super(s42Var, bqdVar, context);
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
        q62 q62Var = new q62(this, context);
        this.P = q62Var;
        final byte b3 = 1;
        this.p0 = i == 1;
        byte b4 = 2;
        boolean z = i == 2;
        this.u0 = z;
        this.t0 = pwa.I0;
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
                            if (j <= wp7.w1(aee.w0).r4.i1.f() * 1000) {
                                try {
                                    if (j2 <= wp7.w1(aee.w0).r4.h1.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        r62 r62Var = new r62();
                                        r62Var.b = file.getName();
                                        r62Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        r62Var.d = split.length > 1 ? split[split.length - 1] : "?";
                                        r62Var.c = an.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            r62Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.P.h).add(r62Var);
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
                    lk4.g(e, true);
                }
            } else {
                c0(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) q62Var.h, new i62(this, (byte) 1));
            }
        } catch (Exception e2) {
            lk4.g(e2, true);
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
        u3b E = this.d.k2.E();
        v3b a = E.a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new h40(this, b4);
        this.U = a;
        a.setSearchFieldHint(oo6.M0(2131745398, null));
        a.setContentDescription(oo6.M0(2131745398, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = fqd.d5;
        hrd.X(searchField, i2, bqdVar);
        hrd.v(searchField, i2, bqdVar);
        hrd.D(searchField, fqd.Ge, bqdVar);
        v3b a2 = E.a(6, this.t0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        this.V = a2;
        a2.setContentDescription(oo6.M0(2131754887, null));
        a2.setVisibility(8);
        a.setVisibility(8);
        ht4 ht4Var = new ht4(context, bqdVar);
        this.b0 = ht4Var;
        addView(ht4Var);
        l62 l62Var = new l62(this, context, ht4Var, bqdVar);
        this.d0 = l62Var;
        addView(l62Var, hyg.c(-1.0f, -1));
        l62Var.setVisibility(8);
        l62Var.setOnTouchListener(new bce((byte) 1));
        m62 m62Var = new m62(this, context, bqdVar, (byte) 0);
        this.O = m62Var;
        m62Var.setSectionsType(2);
        m62Var.setVerticalScrollBarEnabled(false);
        em4 em4Var = new em4(an.M(56.0f), 0, m62Var);
        this.R = em4Var;
        m62Var.setLayoutManager(em4Var);
        m62Var.setClipToPadding(false);
        q62 q62Var2 = new q62(this, context);
        this.Q = q62Var2;
        m62Var.setAdapter(q62Var2);
        addView(m62Var, hyg.c(-1.0f, -1));
        m62Var.setVisibility(8);
        m62 m62Var2 = new m62(this, context, bqdVar, (byte) 1);
        this.N = m62Var2;
        m62Var2.z1();
        setBlur3Capture(m62Var2);
        this.r = true;
        this.n = true;
        m62Var2.setSectionsType(2);
        m62Var2.setVerticalScrollBarEnabled(false);
        u52 u52Var = new u52(this, an.M(56.0f) + this.d.W.c, m62Var2, b3);
        this.T = u52Var;
        m62Var2.setLayoutManager(u52Var);
        m62Var2.setClipToPadding(false);
        m62Var2.setAdapter(this.P);
        addView(m62Var2, hyg.c(-1.0f, -1));
        this.S = new x62(this, context);
        m62Var2.setOnScrollListener(new x(this, (byte) 21));
        m62Var2.setOnItemClickListener(new dn9(this) { // from class: h62
            public final /* synthetic */ y62 b;

            {
                this.b = this;
            }

            @Override // dn9
            public final void e(int i3, View view) {
                byte b5 = b;
                y62 y62Var = this.b;
                switch (b5) {
                    case 0:
                        y62Var.f0(i3, view);
                        break;
                    default:
                        fq4 fq4Var = y62Var.W;
                        fq4Var.P0(true);
                        x62 x62Var = y62Var.S;
                        ArrayList arrayList = fq4Var.i3;
                        dq4 dq4Var = arrayList.isEmpty() ? fq4.n3[i3] : (dq4) arrayList.get(i3);
                        s42 s42Var2 = x62Var.b0.d;
                        ArrayList arrayList2 = x62Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (dq4Var.b((dq4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(dq4Var);
                        s42Var2.k2.setSearchFilter(dq4Var);
                        s42Var2.k2.setSearchFieldText("");
                        x62Var.a0(null, null, true);
                        break;
                }
            }
        });
        m62Var2.setOnItemLongClickListener(new te1((Object) this, (byte) 17));
        fq4 fq4Var = new fq4(context, bqdVar);
        this.W = fq4Var;
        fq4Var.setOnItemClickListener(new dn9(this) { // from class: h62
            public final /* synthetic */ y62 b;

            {
                this.b = this;
            }

            @Override // dn9
            public final void e(int i3, View view) {
                byte b5 = b3;
                y62 y62Var = this.b;
                switch (b5) {
                    case 0:
                        y62Var.f0(i3, view);
                        break;
                    default:
                        fq4 fq4Var2 = y62Var.W;
                        fq4Var2.P0(true);
                        x62 x62Var = y62Var.S;
                        ArrayList arrayList = fq4Var2.i3;
                        dq4 dq4Var = arrayList.isEmpty() ? fq4.n3[i3] : (dq4) arrayList.get(i3);
                        s42 s42Var2 = x62Var.b0.d;
                        ArrayList arrayList2 = x62Var.V;
                        if (!arrayList2.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (dq4Var.b((dq4) arrayList2.get(i4))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(dq4Var);
                        s42Var2.k2.setSearchFilter(dq4Var);
                        s42Var2.k2.setSearchFieldText("");
                        x62Var.a0(null, null, true);
                        break;
                }
            }
        });
        hrd.h(fqd.b5, bqdVar, fq4Var);
        addView(fq4Var, hyg.e(-1, 44, 48));
        fq4Var.setTranslationY(-an.M(44.0f));
        fq4Var.setVisibility(4);
        h0();
        o0();
        m0();
    }

    private int getTopForScroll() {
        m62 m62Var = this.N;
        View childAt = m62Var.getChildAt(0);
        qo9 J = m62Var.J(childAt);
        int i = -m62Var.getPaddingTop();
        return (J == null || J.b() != 0) ? i : childAt.getTop() + i;
    }

    @Override // g42
    public final void A(boolean z) {
        this.x0 = z;
        this.V.setVisibility(z ? 0 : 8);
        if (z) {
            o0();
        } else {
            this.U.setVisibility(8);
        }
    }

    @Override // g42
    public final void I(int i) {
        if (i == 6) {
            pwa.I0 = !pwa.I0;
            SharedPreferences.Editor edit = wp7.g1().edit();
            edit.putBoolean("sortFilesByName", pwa.I0);
            edit.apply();
            this.t0 = pwa.I0;
            q62 q62Var = this.P;
            Collections.sort((ArrayList) q62Var.h, new i62(this, (byte) 1));
            if (this.g0 != null) {
                Collections.sort(q62Var.e, new i62(this, (byte) 0));
            }
            q62Var.f();
            this.V.setIcon(this.t0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        }
    }

    @Override // g42
    public final void L(int i, int i2) {
        int M;
        s42 s42Var = this.d;
        o3b o3bVar = s42Var.k2;
        b42 b42Var = s42Var.B2;
        boolean z = o3bVar.Q || b42Var.J() > an.M(20.0f);
        s42Var.M = !z;
        if (z || b42Var.J() > an.M(20.0f)) {
            M = an.M(56.0f);
        } else {
            M = (s42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - an.M(1.0f);
            if (M < 0) {
                M = 0;
            }
        }
        this.N.y1(0, M + s42Var.W.c, 0, this.f);
        ((FrameLayout.LayoutParams) this.W.getLayoutParams()).topMargin = s42Var.N0() + s42Var.W.c;
    }

    @Override // g42
    public final void M() {
        q62 q62Var = this.P;
        if (q62Var != null) {
            q62Var.f();
        }
        x62 x62Var = this.S;
        if (x62Var != null) {
            x62Var.f();
        }
    }

    @Override // g42
    public final void T(g42 g42Var) {
        this.j0.clear();
        this.l0.clear();
        this.S.V.clear();
        this.k0.clear();
        this.P.f.clear();
        h0();
        o0();
        m0();
        setHeaderTitle(oo6.M0(2131745213, null));
        this.T.g1(0, 0);
    }

    @Override // g42
    public final void V() {
        this.N.E0(0);
    }

    @Override // g42
    public final boolean W(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.j0.size();
        HashMap hashMap = this.l0;
        if ((size == 0 && hashMap.size() == 0) || this.i0 == null || this.c0) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((hh7) hashMap.get((fp4) it.next()));
        }
        final ArrayList arrayList2 = new ArrayList(this.k0);
        s42 s42Var = this.d;
        CharSequence[] charSequenceArr = {s42Var.j0().getText()};
        final ArrayList Z = c57.e0(s42Var.Q2).Z(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return dl.Y(s42Var.Q2, s42Var.k0(), s42Var.f0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new ege() { // from class: g62
            @Override // ege
            public final void a(Object obj) {
                y62 y62Var = y62.this;
                y62Var.c0 = true;
                y62Var.i0.m(arrayList2, charSequence, Z, arrayList, z, i, j, z2, ((Long) obj).longValue());
                y62Var.d.V(true);
            }
        }, 0L);
    }

    @Override // g42
    public final boolean Z() {
        return false;
    }

    public final void c0(File file) {
        File[] listFiles = file.listFiles();
        File k = gk4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    c0(file2);
                } else if (!file2.equals(k)) {
                    r62 r62Var = new r62();
                    r62Var.b = file2.getName();
                    r62Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    r62Var.d = split.length > 1 ? split[split.length - 1] : "?";
                    r62Var.c = an.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        r62Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.P.h).add(r62Var);
                }
            }
        }
    }

    public final boolean d0(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(gk4.F(file));
        if (file.length() == 0 || mimeTypeFromExtension == null || !d3a.i.contains(mimeTypeFromExtension)) {
            new w51(this.d.b, null).u(oo6.a0("InvalidFormatError", null, 2131748823, new Object[0]), oo6.M0(2131751026, null), null).j();
            return false;
        }
        if (file.length() > wp7.w1(aee.w0).r4.h1.f()) {
            new w51(this.d.b, null).u(oo6.a0("TooLargeError", null, 2131743490, new Object[0]), oo6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(wp7.w1(aee.w0).r4.h1.f() / 1024)), null).j();
            return false;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception unused) {
            i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (i <= wp7.w1(aee.w0).r4.i1.f() * 1000) {
            return true;
        }
        new w51(this.d.b, null).u(oo6.a0("TooLongError", null, 2131743489, new Object[0]), oo6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(wp7.w1(aee.w0).r4.i1.f())), null).j();
        return false;
    }

    public final void f0(int i, View view) {
        Object O;
        int i2;
        un9 adapter = this.N.getAdapter();
        q62 q62Var = this.P;
        if (adapter == q62Var) {
            O = q62Var.E(i);
        } else {
            x62 x62Var = this.S;
            O = x62Var.O(x62Var.S(i), x62Var.Q(i));
        }
        if (!(O instanceof r62)) {
            i0(view, O);
            return;
        }
        r62 r62Var = (r62) O;
        File file = r62Var.f;
        boolean isExternalStorageManager = Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : false;
        byte b = 8;
        if (!z31.b && (((i2 = r62Var.a) == R.drawable.files_storage || i2 == R.drawable.files_internal) && !isExternalStorageManager)) {
            s42 s42Var = this.d;
            b42 b42Var = s42Var.B2;
            bqd bqdVar = s42Var.a;
            int i3 = s42Var.Q2;
            if (s42Var.O2 == null || s42Var.O0 - s42Var.P0 >= 0) {
                this.i0.D();
                return;
            } else if (wp7.w1(i3).T3() || wp7.w1(i3).r4.x1.f() <= s42Var.P0) {
                uwb.v(null, 2131743489, new w51(b42Var, bqdVar), bqdVar);
                return;
            } else {
                new w51(b42Var, bqdVar).f(wp7.w1(i3).r4.x1.f(), new pt0(s42Var, b)).j();
                return;
            }
        }
        if (file != null) {
            if (!file.isDirectory()) {
                i0(view, r62Var);
                return;
            }
            p62 p62Var = new p62();
            View childAt = this.N.getChildAt(0);
            qo9 J = this.N.J(childAt);
            if (J != null) {
                J.b();
                childAt.getTop();
                p62Var.a = this.g0;
                p62Var.b = getHeaderTitle() != null ? getHeaderTitle().toString() : null;
                j0();
                this.P.f.add(p62Var);
                if (!g0(file)) {
                    this.P.f.remove(p62Var);
                    return;
                } else {
                    k0(1);
                    setHeaderTitle(r62Var.b);
                    return;
                }
            }
            return;
        }
        int i4 = r62Var.a;
        if (i4 == R.drawable.files_gallery) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            e eVar = this.d.n1;
            qx1 qx1Var = eVar instanceof qx1 ? (qx1) eVar : null;
            dr drVar = new dr((byte) 5);
            drVar.q(r35.n != null ? r35.n.d : null, new tz1(b));
            bp8 bp8Var = new bp8(0, (v07) drVar.f, hashMap, arrayList, 0, qx1Var != null, qx1Var, false);
            bp8Var.p0 = true;
            bp8Var.w0 = new fa7(this, hashMap, arrayList);
            bp8Var.s0(this.n0, false);
            e eVar2 = this.d.n1;
            if (eVar2 != null) {
                eVar2.presentFragment(bp8Var);
            } else {
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(bp8Var);
                }
            }
            this.d.V(true);
            return;
        }
        if (i4 == R.drawable.files_music) {
            o62 o62Var = this.i0;
            if (o62Var != null) {
                o62Var.Y();
                return;
            }
            return;
        }
        int topForScroll = getTopForScroll();
        j0();
        p62 p62Var2 = (p62) jl4.n(1, this.P.f);
        setHeaderTitle(p62Var2.b);
        File file2 = p62Var2.a;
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
        q62 q62Var;
        this.f0 = false;
        boolean canRead = file.canRead();
        m62 m62Var = this.N;
        String str = null;
        q62 q62Var2 = this.P;
        if (!canRead) {
            if ((!file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) && !file.getAbsolutePath().startsWith("/sdcard") && !file.getAbsolutePath().startsWith("/mnt/sdcard")) || Environment.getExternalStorageState().equals("mounted") || Environment.getExternalStorageState().equals("mounted_ro")) {
                l0(oo6.M0(2131754706, null));
                return false;
            }
            this.g0 = file;
            q62Var2.e.clear();
            Environment.getExternalStorageState();
            an.y(m62Var);
            this.m0 = true;
            q62Var2.f();
            return true;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                l0(oo6.M0(2131743328, null));
                return false;
            }
            this.g0 = file;
            ArrayList arrayList = q62Var2.e;
            ArrayList arrayList2 = q62Var2.f;
            ArrayList arrayList3 = q62Var2.e;
            arrayList.clear();
            File k = gk4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    q62Var = q62Var2;
                } else {
                    r62 r62Var = new r62();
                    r62Var.b = file3.getName();
                    r62Var.f = file3;
                    if (file3.isDirectory()) {
                        r62Var.a = R.drawable.files_folder;
                        r62Var.c = oo6.M0(2131750603, str);
                        q62Var = q62Var2;
                    } else {
                        this.f0 = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        r62Var.d = split.length > 1 ? split[split.length - 1] : "?";
                        q62Var = q62Var2;
                        r62Var.c = an.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            r62Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(r62Var);
                }
                i++;
                q62Var2 = q62Var;
                str = null;
            }
            q62 q62Var3 = q62Var2;
            r62 r62Var2 = new r62();
            r62Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((p62) w50.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    r62Var2.c = oo6.M0(2131750603, null);
                } else {
                    r62Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                r62Var2.c = oo6.M0(2131750603, null);
            }
            r62Var2.a = R.drawable.files_folder;
            r62Var2.f = file2;
            arrayList3.add(0, r62Var2);
            if (this.g0 != null) {
                Collections.sort(q62Var3.e, new i62(this, (byte) 0));
            }
            o0();
            an.y(m62Var);
            this.m0 = true;
            int topForScroll = getTopForScroll();
            q62Var3.f();
            this.T.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            l0(e.getLocalizedMessage());
            return false;
        }
    }

    @Override // g42
    public int getButtonsHideOffset() {
        return an.M(62.0f);
    }

    @Override // g42
    public int getCurrentItemTop() {
        m62 m62Var = this.N;
        if (m62Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = m62Var.getChildAt(0);
        zm9 zm9Var = (zm9) m62Var.J(childAt);
        int y = ((((int) childAt.getY()) - this.d.W.c) - an.M(4.0f)) - an.M(8.0f);
        if (y > 0 && zm9Var != null && zm9Var.b() == 0) {
            i = y;
        }
        if (y < 0 || zm9Var == null || zm9Var.b() != 0) {
            y = i;
        }
        return an.M(13.0f) + y;
    }

    @Override // g42
    public int getFirstOffset() {
        return an.M(5.0f) + getListTopPadding();
    }

    @Override // g42
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // g42
    public int getSelectedItemsCount() {
        return this.l0.size() + this.j0.size();
    }

    @Override // g42
    public ArrayList<jrd> getThemeDescriptions() {
        ArrayList<jrd> arrayList = new ArrayList<>();
        arrayList.add(new jrd(this.U.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.d5));
        int i = fqd.u5;
        m62 m62Var = this.N;
        arrayList.add(new jrd(m62Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(m62Var, 32, new Class[]{iua.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.V6));
        arrayList.add(new jrd(m62Var, 48, new Class[]{iua.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.U6));
        arrayList.add(new jrd(m62Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.c6));
        arrayList.add(new jrd(m62Var, 0, new Class[]{View.class}, fqd.h0, (Drawable[]) null, (ird) null, fqd.X6));
        arrayList.add(new jrd(m62Var, 4, new Class[]{rwa.class}, new String[]{"nameTextView"}, (Drawable[]) null, (ird) null, fqd.A6));
        arrayList.add(new jrd(m62Var, 4, new Class[]{rwa.class}, new String[]{"dateTextView"}, (Drawable[]) null, (ird) null, fqd.u6));
        arrayList.add(new jrd(m62Var, TLObject.FLAG_13, new Class[]{rwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.c7));
        arrayList.add(new jrd(m62Var, TLObject.FLAG_14, new Class[]{rwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.e7));
        arrayList.add(new jrd(m62Var, 8, new Class[]{rwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (ird) null, fqd.ij));
        arrayList.add(new jrd(m62Var, 40, new Class[]{rwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (ird) null, fqd.jj));
        arrayList.add(new jrd(m62Var, 4, new Class[]{rwa.class}, new String[]{"extTextView"}, (Drawable[]) null, (ird) null, fqd.kj));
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
        s42 s42Var;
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
            r62 r62Var = new r62();
            if (Environment.isExternalStorageRemovable()) {
                r62Var.b = oo6.M0(2131745402, null);
                r62Var.a = R.drawable.files_internal;
                r62Var.c = oo6.M0(2131750779, null);
            } else {
                r62Var.b = oo6.M0(2131748830, null);
                r62Var.a = R.drawable.files_storage;
                r62Var.c = oo6.M0(2131748832, null);
            }
            r62Var.f = Environment.getExternalStorageDirectory();
            this.P.e.add(r62Var);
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
                            if (z31.a) {
                                lk4.b(readLine);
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
                                    r62 r62Var2 = new r62();
                                    if (nextToken.toLowerCase().contains("sd")) {
                                        r62Var2.b = oo6.M0(2131745402, null);
                                    } else {
                                        r62Var2.b = oo6.M0(2131750778, null);
                                    }
                                    r62Var2.c = oo6.M0(2131750779, null);
                                    r62Var2.a = R.drawable.files_internal;
                                    r62Var2.f = new File(nextToken);
                                    this.P.e.add(r62Var2);
                                } catch (Exception e2) {
                                    lk4.g(e2, true);
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    lk4.g(e, true);
                }
                try {
                    break;
                } catch (Exception e4) {
                    lk4.g(e4, true);
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception e5) {
                        lk4.g(e5, true);
                    }
                }
                throw th;
            }
        }
        bufferedReader.close();
        try {
            File file = new File(a.b.getExternalFilesDir(null), "Telegram");
            if (file.exists()) {
                r62 r62Var3 = new r62();
                r62Var3.b = "Telegram";
                r62Var3.c = oo6.M0(2131754194, null);
                r62Var3.a = R.drawable.files_folder;
                r62Var3.f = file;
                this.P.e.add(r62Var3);
            }
        } catch (Exception e6) {
            lk4.g(e6, true);
        }
        if (!this.u0 && ((s42Var = this.d) == null || !s42Var.L0)) {
            r62 r62Var4 = new r62();
            r62Var4.b = oo6.M0(2131750364, null);
            r62Var4.c = oo6.M0(2131750357, null);
            r62Var4.a = R.drawable.files_gallery;
            r62Var4.f = null;
            this.P.e.add(r62Var4);
        }
        if (this.p0) {
            r62 r62Var5 = new r62();
            r62Var5.b = oo6.M0(2131753905, null);
            r62Var5.c = oo6.M0(2131747949, null);
            r62Var5.a = R.drawable.files_music;
            r62Var5.f = null;
            this.P.e.add(r62Var5);
        }
        if (!((ArrayList) this.P.h).isEmpty()) {
            this.f0 = true;
        }
        an.y(this.N);
        this.m0 = true;
        this.P.f();
    }

    @Override // g42
    public final void i() {
        v3b v3bVar = this.U;
        if (v3bVar != null) {
            try {
                if (v3bVar.getSearchField() != null) {
                    v3bVar.getSearchField().setCursorColor(fqd.u0(fqd.d5, this.c));
                }
            } catch (Exception e) {
                lk4.g(e, true);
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
        boolean z2 = obj instanceof r62;
        ArrayList arrayList = this.k0;
        s42 s42Var = this.d;
        HashMap hashMap = this.j0;
        HashMap hashMap2 = this.l0;
        boolean z3 = false;
        if (!z2) {
            if (obj instanceof hh7) {
                hh7 hh7Var = (hh7) obj;
                fp4 fp4Var = new fp4(hh7Var.i1(), hh7.E0(hh7Var.k));
                if (hashMap2.containsKey(fp4Var)) {
                    hashMap2.remove(fp4Var);
                } else if (hashMap2.size() < 100) {
                    hashMap2.put(fp4Var, hh7Var);
                    z3 = true;
                }
                z = z3;
                if (s42Var.L0) {
                }
            }
            return false;
        }
        r62 r62Var = (r62) obj;
        File file = r62Var.f;
        if (file != null && !file.isDirectory()) {
            String absolutePath = r62Var.f.getAbsolutePath();
            if (hashMap.containsKey(absolutePath)) {
                hashMap.remove(absolutePath);
                arrayList.remove(absolutePath);
                z = false;
            } else {
                if (!r62Var.f.canRead()) {
                    l0(oo6.M0(2131754706, null));
                    return false;
                }
                if (this.o0 && r62Var.e == null) {
                    l0(oo6.a0("PassportUploadNotImage", null, 2131747015, new Object[0]));
                    return false;
                }
                if ((r62Var.f.length() > 2097152000 && !aee.h(aee.w0).p()) || r62Var.f.length() > 4194304000L) {
                    ih6 ih6Var = new ih6(6, aee.w0, null, s42Var.b.getContext(), s42Var.n1);
                    ih6Var.H2 = true;
                    ih6Var.s1();
                    ih6Var.show();
                    return false;
                }
                if (this.n0 >= 0) {
                    int size = hashMap.size();
                    int i = this.n0;
                    if (size >= i) {
                        l0(oo6.a0("PassportUploadMaxReached", null, 2131747016, oo6.G(i, "Files", new Object[0])));
                        return false;
                    }
                }
                if ((!this.u0 || d0(r62Var.f)) && r62Var.f.length() != 0) {
                    boolean z4 = s42Var.f2;
                    hashMap.put(absolutePath, r62Var);
                    arrayList.add(absolutePath);
                    z = true;
                }
            }
            this.m0 = false;
            if (s42Var.L0) {
                if (view instanceof rwa) {
                    ((rwa) view).b(z, true);
                }
                s42Var.m1(z ? 1 : 2);
                return true;
            }
            if ((!hashMap.isEmpty() || !hashMap2.isEmpty()) && this.i0 != null && !this.c0) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = hashMap2.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((hh7) hashMap2.get((fp4) it.next()));
                }
                this.i0.m(new ArrayList(arrayList), null, null, arrayList2, false, 0, 0L, false, 0L);
            }
            return true;
        }
        return false;
    }

    @Override // g42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.d0);
        m62 m62Var = this.O;
        int indexOfChild = indexOfChild(m62Var);
        m62 m62Var2 = this.N;
        if (indexOfChild < indexOfChild(m62Var2)) {
            arrayList.add(m62Var);
            arrayList.add(m62Var2);
        } else {
            arrayList.add(m62Var2);
            arrayList.add(m62Var);
        }
    }

    public final void j0() {
        View m;
        q62 q62Var = this.Q;
        q62Var.f.clear();
        ArrayList arrayList = q62Var.f;
        q62 q62Var2 = this.P;
        arrayList.addAll(q62Var2.f);
        ArrayList arrayList2 = q62Var.e;
        arrayList2.clear();
        arrayList2.addAll(q62Var2.e);
        ArrayList arrayList3 = (ArrayList) q62Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) q62Var2.h);
        q62Var.f();
        m62 m62Var = this.O;
        m62Var.setVisibility(0);
        m62 m62Var2 = this.N;
        m62Var.setPadding(m62Var2.getPaddingLeft(), m62Var2.getPaddingTop(), m62Var2.getPaddingRight(), m62Var2.getPaddingBottom());
        u52 u52Var = this.T;
        int K0 = u52Var.K0();
        if (K0 < 0 || (m = u52Var.m(K0)) == null) {
            return;
        }
        this.R.g1(K0, m.getTop() - m62Var.getPaddingTop());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0(final int i) {
        m62 m62Var;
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
            m62Var = this.N;
            if (i2 >= childCount) {
                i2 = 0;
                break;
            } else if (getChildAt(i2) == m62Var) {
                break;
            } else {
                i2++;
            }
        }
        m62 m62Var2 = this.O;
        if (i == 1) {
            M = an.M(150.0f);
            m62Var2.setAlpha(1.0f);
            m62Var2.setScaleX(1.0f);
            m62Var2.setScaleY(1.0f);
            m62Var2.setTranslationX(0.0f);
            removeView(m62Var2);
            addView(m62Var2, i2);
            m62Var2.setVisibility(0);
            m62Var.setTranslationX(M);
            m62Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.w0 = ofFloat;
        } else {
            M = an.M(150.0f);
            m62Var.setAlpha(0.0f);
            m62Var.setScaleX(0.95f);
            m62Var.setScaleY(0.95f);
            m62Var2.setScaleX(1.0f);
            m62Var2.setScaleY(1.0f);
            m62Var2.setTranslationX(0.0f);
            m62Var2.setAlpha(1.0f);
            removeView(m62Var2);
            addView(m62Var2, i2 + 1);
            m62Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: j62
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                y62 y62Var = y62.this;
                m62 m62Var3 = y62Var.N;
                m62 m62Var4 = y62Var.O;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    m62Var3.setTranslationX(f);
                    m62Var3.setAlpha(1.0f - floatValue);
                    m62Var3.invalidate();
                    m62Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    m62Var4.setScaleX(f2);
                    m62Var4.setScaleY(f2);
                    return;
                }
                m62Var4.setTranslationX(f);
                m62Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                m62Var4.invalidate();
                m62Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                m62Var3.setScaleX(f3);
                m62Var3.setScaleY(f3);
                m62Var4.invalidate();
            }
        });
        this.w0.addListener(new k01(this, (byte) 19));
        ValueAnimator valueAnimator2 = this.w0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.w0.setInterpolator(c93.f);
        this.w0.start();
    }

    public final void l0(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = oo6.M0(R.string.AppName, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = str;
        w50.v(null, 2131747396, alertDialog$Builder, null);
    }

    public final void m0() {
        un9 adapter = this.N.getAdapter();
        boolean z = true;
        x62 x62Var = this.S;
        if (adapter != x62Var ? this.P.b() != 1 : !(x62Var.s.isEmpty() && x62Var.T.isEmpty())) {
            z = false;
        }
        this.d0.setVisibility(z ? 0 : 8);
        n0();
    }

    public final void n0() {
        View childAt;
        l62 l62Var = this.d0;
        if (l62Var.getVisibility() != 0 || (childAt = this.N.getChildAt(0)) == null) {
            return;
        }
        float translationY = l62Var.getTranslationY();
        this.e0 = (childAt.getTop() + (l62Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        l62Var.setTranslationY(translationY);
    }

    public final void o0() {
        v3b v3bVar = this.U;
        if (v3bVar == null || v3bVar.w()) {
            return;
        }
        v3bVar.setVisibility((this.x0 && (this.f0 || this.P.f.isEmpty())) ? 0 : 8);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        n0();
    }

    @Override // g42
    public final int r() {
        return 1;
    }

    @Override // g42
    public final boolean s() {
        q62 q62Var = this.P;
        if (q62Var.f.size() <= 0) {
            return false;
        }
        j0();
        p62 p62Var = (p62) jl4.n(1, q62Var.f);
        setHeaderTitle(p62Var.b);
        int topForScroll = getTopForScroll();
        File file = p62Var.a;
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

    public void setDelegate(o62 o62Var) {
        this.i0 = o62Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.n0 = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override // g42
    public final void w() {
        try {
            if (this.h0) {
                a.b.unregisterReceiver(this.v0);
                this.h0 = false;
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        this.d.k2.y(true);
        u3b E = this.d.k2.E();
        E.removeView(this.V);
        E.removeView(this.U);
    }
}
