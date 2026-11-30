// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Paint;
import android.graphics.Point;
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
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z32 extends k12 {
    public final y32 E;
    public final v22 F;
    public final r7 G;
    public final r7 H;
    public final oi4 I;
    public AnimatorSet J;
    public final pl4 K;
    public boolean L;
    public final m32 M;
    public float N;
    public boolean O;
    public File P;
    public boolean Q;
    public p32 R;
    public final HashMap S;
    public final ArrayList T;
    public final HashMap U;
    public boolean V;
    public int W;
    public boolean a0;
    public final boolean b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public final zj f0;
    public ValueAnimator g0;
    public byte n;
    public final n32 r;
    public final n32 s;
    public final r32 w;
    public final r32 x;
    public final pe4 y;

    public z32(int i, s12 s12Var, kqb kqbVar, Context context) {
        super(s12Var, kqbVar, context);
        Cursor cursor;
        final byte b = 0;
        this.Q = false;
        this.S = new HashMap();
        this.T = new ArrayList();
        this.U = new HashMap();
        this.W = -1;
        int i2 = 3;
        this.f0 = new zj(this, (byte) 3);
        r32 r32Var = new r32(this, context);
        this.w = r32Var;
        final byte b2 = 1;
        this.b0 = i == 1;
        byte b3 = 2;
        boolean z = i == 2;
        this.e0 = z;
        this.d0 = kha.I0;
        try {
            if (z) {
                try {
                    Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "duration", "_size", "mime_type"}, "is_music != 0", null, "date_added DESC");
                    while (query.moveToNext()) {
                        try {
                            File file = new File(query.getString(1));
                            long j = query.getLong(2);
                            long j2 = query.getLong(i2);
                            String string = query.getString(4);
                            cursor = query;
                            if (j <= ce7.s1(pdc.t0).l4.a1.f() * 1000) {
                                try {
                                    if (j2 <= ce7.s1(pdc.t0).l4.Z0.f() && (TextUtils.isEmpty(string) || "audio/mpeg".equals(string) || !"audio/mpeg4".equals(string))) {
                                        s32 s32Var = new s32();
                                        s32Var.b = file.getName();
                                        s32Var.f = file;
                                        String name = file.getName();
                                        String[] split = name.split("\\.");
                                        s32Var.d = split.length > 1 ? split[split.length - 1] : "?";
                                        s32Var.c = gl.j0(file.length(), false, false);
                                        String lowerCase = name.toLowerCase();
                                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                                            s32Var.e = file.getAbsolutePath();
                                        }
                                        ((ArrayList) this.w.h).add(s32Var);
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
                            i2 = 3;
                        } catch (Throwable th4) {
                            th = th4;
                            cursor = query;
                        }
                    }
                    query.close();
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            } else {
                O(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS));
                Collections.sort((ArrayList) r32Var.h, new j32(this, (byte) 1));
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
        this.c0 = false;
        if (!this.Q) {
            this.Q = true;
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
                a.b.registerReceiver(this.f0, intentFilter, 4);
            } else {
                a.b.registerReceiver(this.f0, intentFilter);
            }
        }
        r6 u = this.b.U2.u();
        r7 a = u.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new q10(this, b3);
        this.G = a;
        a.setSearchFieldHint(sc6.M0(2131745556, null));
        a.setContentDescription(sc6.M0(2131745556, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i3 = pqb.j5;
        nrb.X(searchField, i3, kqbVar);
        nrb.v(searchField, i3, kqbVar);
        nrb.D(searchField, pqb.Me, kqbVar);
        r7 a2 = u.a(6, this.d0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        this.H = a2;
        a2.setContentDescription(sc6.M0(2131754887, null));
        pl4 pl4Var = new pl4(context, kqbVar);
        this.K = pl4Var;
        addView(pl4Var);
        m32 m32Var = new m32(this, context, pl4Var, kqbVar);
        this.M = m32Var;
        addView(m32Var, que.c(-1.0f, -1));
        m32Var.setVisibility(8);
        m32Var.setOnTouchListener(new e02((byte) 1));
        n32 n32Var = new n32(this, context, kqbVar, (byte) 0);
        this.s = n32Var;
        n32Var.setSectionsType(2);
        n32Var.setVerticalScrollBarEnabled(false);
        pe4 pe4Var = new pe4(gl.M(56.0f), 0, n32Var);
        this.y = pe4Var;
        n32Var.setLayoutManager(pe4Var);
        n32Var.setClipToPadding(false);
        r32 r32Var2 = new r32(this, context);
        this.x = r32Var2;
        n32Var.setAdapter(r32Var2);
        addView(n32Var, que.c(-1.0f, -1));
        n32Var.setVisibility(8);
        n32 n32Var2 = new n32(this, context, kqbVar, (byte) 1);
        this.r = n32Var2;
        n32Var2.u1();
        setBlur3Capture(n32Var2);
        this.d = n32Var2;
        this.h = true;
        this.f = true;
        n32Var2.setSectionsType(2);
        n32Var2.setVerticalScrollBarEnabled(false);
        v22 v22Var = new v22(this, gl.M(56.0f) + gl.m, n32Var2, b2);
        this.F = v22Var;
        n32Var2.setLayoutManager(v22Var);
        n32Var2.setClipToPadding(false);
        n32Var2.setAdapter(this.w);
        addView(n32Var2, que.c(-1.0f, -1));
        this.E = new y32(this, context);
        n32Var2.setOnScrollListener(new y(this, (byte) 19));
        n32Var2.setOnItemClickListener(new z89(this) { // from class: i32
            public final /* synthetic */ z32 b;

            {
                this.b = this;
            }

            @Override // z89
            public final void e(int i4, View view) {
                byte b4 = b;
                z32 z32Var = this.b;
                switch (b4) {
                    case 0:
                        z32Var.Q(i4, view);
                        break;
                    default:
                        oi4 oi4Var = z32Var.I;
                        oi4Var.L0(true);
                        y32 y32Var = z32Var.E;
                        ArrayList arrayList = oi4Var.f3;
                        mi4 mi4Var = arrayList.isEmpty() ? oi4.k3[i4] : (mi4) arrayList.get(i4);
                        s12 s12Var2 = y32Var.Y.b;
                        ArrayList arrayList2 = y32Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                if (mi4Var.b((mi4) arrayList2.get(i5))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(mi4Var);
                        s12Var2.U2.setSearchFilter(mi4Var);
                        s12Var2.U2.setSearchFieldText("");
                        y32Var.a0(null, null, true);
                        break;
                }
            }
        });
        n32Var2.setOnItemLongClickListener(new td1((Object) this, (byte) 16));
        oi4 oi4Var = new oi4(context, kqbVar);
        this.I = oi4Var;
        oi4Var.setOnItemClickListener(new z89(this) { // from class: i32
            public final /* synthetic */ z32 b;

            {
                this.b = this;
            }

            @Override // z89
            public final void e(int i4, View view) {
                byte b4 = b2;
                z32 z32Var = this.b;
                switch (b4) {
                    case 0:
                        z32Var.Q(i4, view);
                        break;
                    default:
                        oi4 oi4Var2 = z32Var.I;
                        oi4Var2.L0(true);
                        y32 y32Var = z32Var.E;
                        ArrayList arrayList = oi4Var2.f3;
                        mi4 mi4Var = arrayList.isEmpty() ? oi4.k3[i4] : (mi4) arrayList.get(i4);
                        s12 s12Var2 = y32Var.Y.b;
                        ArrayList arrayList2 = y32Var.S;
                        if (!arrayList2.isEmpty()) {
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                if (mi4Var.b((mi4) arrayList2.get(i5))) {
                                    break;
                                }
                            }
                        }
                        arrayList2.add(mi4Var);
                        s12Var2.U2.setSearchFilter(mi4Var);
                        s12Var2.U2.setSearchFieldText("");
                        y32Var.a0(null, null, true);
                        break;
                }
            }
        });
        nrb.h(pqb.h5, kqbVar, oi4Var);
        addView(oi4Var, que.e(-1, 44, 48));
        oi4Var.setTranslationY(-gl.M(44.0f));
        oi4Var.setVisibility(4);
        S();
        Z();
        X();
    }

    private int getTopForScroll() {
        n32 n32Var = this.r;
        View childAt = n32Var.getChildAt(0);
        na9 H = n32Var.H(childAt);
        int i = -n32Var.getPaddingTop();
        return (H == null || H.b() != 0) ? i : childAt.getTop() + i;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    @Override // k12
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int M;
        int i3;
        s12 s12Var = this.b;
        if (s12Var.U2.o0 || s12Var.o3.Q() > gl.M(20.0f)) {
            M = gl.M(56.0f);
            s12Var.r0 = false;
        } else {
            if (!gl.P1()) {
                Point point = gl.q;
                if (point.x > point.y) {
                    i3 = (int) (i2 / 3.5f);
                    M = i3 - gl.M(1.0f);
                    if (M < 0) {
                        M = 0;
                    }
                    s12Var.r0 = true;
                }
            }
            i3 = (i2 / 5) << 1;
            M = i3 - gl.M(1.0f);
            if (M < 0) {
            }
            s12Var.r0 = true;
        }
        this.r.t1(0, M + gl.m, 0, this.e);
        ((FrameLayout.LayoutParams) this.I.getLayoutParams()).topMargin = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
    }

    @Override // k12
    public final void D() {
        r32 r32Var = this.w;
        if (r32Var != null) {
            r32Var.f();
        }
        y32 y32Var = this.E;
        if (y32Var != null) {
            y32Var.f();
        }
    }

    @Override // k12
    public final void H(k12 k12Var) {
        this.S.clear();
        this.U.clear();
        this.E.S.clear();
        this.T.clear();
        this.w.f.clear();
        S();
        Z();
        X();
        this.b.U2.setTitle(sc6.M0(2131745377, null));
        this.H.setVisibility(0);
        this.F.g1(0, 0);
    }

    @Override // k12
    public final void J() {
        this.r.B0(0);
    }

    @Override // k12
    public final boolean L(final boolean z, final int i, int i2, final long j, final boolean z2) {
        int size = this.S.size();
        HashMap hashMap = this.U;
        if ((size == 0 && hashMap.size() == 0) || this.R == null || this.L) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((y57) hashMap.get((nh4) it.next()));
        }
        final ArrayList arrayList2 = new ArrayList(this.T);
        s12 s12Var = this.b;
        CharSequence[] charSequenceArr = {s12Var.V0().getText()};
        final ArrayList Y = ot6.d0(s12Var.G3).Y(charSequenceArr, true, true);
        final String charSequence = charSequenceArr[0].toString();
        return ij.Y(s12Var.G3, s12Var.W0(), s12Var.S0() + arrayList2.size() + (!TextUtils.isEmpty(charSequence) ? 1 : 0), new gfc() { // from class: h32
            @Override // gfc
            public final void a(Object obj) {
                z32 z32Var = z32.this;
                z32Var.L = true;
                z32Var.R.k(arrayList2, charSequence, Y, arrayList, z, i, j, z2, ((Long) obj).longValue());
                z32Var.b.a(true);
            }
        }, 0L);
    }

    public final void O(File file) {
        File[] listFiles = file.listFiles();
        File k = tc4.k(6);
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory() && file2.getName().equals("Telegram")) {
                    O(file2);
                } else if (!file2.equals(k)) {
                    s32 s32Var = new s32();
                    s32Var.b = file2.getName();
                    s32Var.f = file2;
                    String name = file2.getName();
                    String[] split = name.split("\\.");
                    s32Var.d = split.length > 1 ? split[split.length - 1] : "?";
                    s32Var.c = gl.j0(file2.length(), false, false);
                    String lowerCase = name.toLowerCase();
                    if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                        s32Var.e = file2.getAbsolutePath();
                    }
                    ((ArrayList) this.w.h).add(s32Var);
                }
            }
        }
    }

    public final boolean P(File file) {
        int i;
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(tc4.E(file));
        if (file.length() == 0 || mimeTypeFromExtension == null || !gp9.i.contains(mimeTypeFromExtension)) {
            new e31(this.b.c, null).u(sc6.a0("InvalidFormatError", null, 2131748927, new Object[0]), sc6.M0(2131751060, null), null).j();
            return false;
        }
        if (file.length() > ce7.s1(pdc.t0).l4.Z0.f()) {
            new e31(this.b.c, null).u(sc6.a0("TooLargeError", null, 2131743688, new Object[0]), sc6.a0("ErrorRingtoneSizeTooBig", null, 2131751059, Integer.valueOf(ce7.s1(pdc.t0).l4.Z0.f() / 1024)), null).j();
            return false;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(file));
            i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
        } catch (Exception unused) {
            i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (i <= ce7.s1(pdc.t0).l4.a1.f() * 1000) {
            return true;
        }
        new e31(this.b.c, null).u(sc6.a0("TooLongError", null, 2131743687, new Object[0]), sc6.a0("ErrorRingtoneDurationTooLong", null, 2131751061, Integer.valueOf(ce7.s1(pdc.t0).l4.a1.f())), null).j();
        return false;
    }

    public final void Q(int i, View view) {
        Object O;
        int i2;
        n32 n32Var = this.r;
        r99 adapter = n32Var.getAdapter();
        r32 r32Var = this.w;
        if (adapter == r32Var) {
            O = r32Var.E(i);
        } else {
            y32 y32Var = this.E;
            O = y32Var.O(y32Var.S(i), y32Var.Q(i));
        }
        if (!(O instanceof s32)) {
            T(view, O);
            return;
        }
        s32 s32Var = (s32) O;
        File file = s32Var.f;
        boolean isExternalStorageManager = Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : false;
        boolean z = g11.b;
        s12 s12Var = this.b;
        if (!z && (((i2 = s32Var.a) == R.drawable.files_storage || i2 == R.drawable.files_internal) && !isExternalStorageManager)) {
            f12 f12Var = s12Var.o3;
            int i3 = s12Var.G3;
            if (s12Var.E3 == null || s12Var.E1 - s12Var.F1 >= 0) {
                this.R.z();
                return;
            } else if (ce7.s1(i3).M3() || ce7.s1(i3).l4.p1.f() <= s12Var.F1) {
                new e31(f12Var, s12Var.J0).t(sc6.M0(2131743687, null), s12Var.J0).j();
                return;
            } else {
                new e31(f12Var, s12Var.J0).f(ce7.s1(i3).l4.p1.f(), new vq0(s12Var, (byte) 5)).j();
                return;
            }
        }
        if (file != null) {
            if (!file.isDirectory()) {
                T(view, s32Var);
                return;
            }
            q32 q32Var = new q32();
            View childAt = n32Var.getChildAt(0);
            na9 H = n32Var.H(childAt);
            if (H != null) {
                H.b();
                childAt.getTop();
                q32Var.a = this.P;
                q32Var.b = s12Var.U2.getTitle();
                U();
                r32Var.f.add(q32Var);
                if (!R(file)) {
                    r32Var.f.remove(q32Var);
                    return;
                } else {
                    V(1);
                    s12Var.U2.setTitle(s32Var.b);
                    return;
                }
            }
            return;
        }
        int i4 = s32Var.a;
        if (i4 == R.drawable.files_gallery) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            e eVar = s12Var.Z1;
            cv1 cv1Var = eVar instanceof cv1 ? (cv1) eVar : null;
            jb8 jb8Var = new jb8(0, MediaController.a2, hashMap, arrayList, 0, cv1Var != null, cv1Var, false);
            jb8Var.m0 = true;
            jb8Var.t0 = new vy6(this, hashMap, arrayList);
            jb8Var.i0(this.W, false);
            e eVar2 = s12Var.Z1;
            if (eVar2 != null) {
                eVar2.presentFragment(jb8Var);
            } else {
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(jb8Var);
                }
            }
            s12Var.a(true);
            return;
        }
        if (i4 == R.drawable.files_music) {
            p32 p32Var = this.R;
            if (p32Var != null) {
                p32Var.R();
                return;
            }
            return;
        }
        int topForScroll = getTopForScroll();
        U();
        q32 q32Var2 = (q32) me4.l(1, r32Var.f);
        s12Var.U2.setTitle(q32Var2.b);
        File file2 = q32Var2.a;
        if (file2 != null) {
            R(file2);
        } else {
            S();
        }
        Z();
        this.F.g1(0, topForScroll);
        V(2);
    }

    public final boolean R(File file) {
        File file2;
        r32 r32Var;
        this.O = false;
        boolean canRead = file.canRead();
        n32 n32Var = this.r;
        String str = null;
        r32 r32Var2 = this.w;
        if (!canRead) {
            if ((!file.getAbsolutePath().startsWith(Environment.getExternalStorageDirectory().toString()) && !file.getAbsolutePath().startsWith("/sdcard") && !file.getAbsolutePath().startsWith("/mnt/sdcard")) || Environment.getExternalStorageState().equals("mounted") || Environment.getExternalStorageState().equals("mounted_ro")) {
                W(sc6.M0(2131754706, null));
                return false;
            }
            this.P = file;
            r32Var2.e.clear();
            Environment.getExternalStorageState();
            gl.y(n32Var);
            this.V = true;
            r32Var2.f();
            return true;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                W(sc6.M0(2131743526, null));
                return false;
            }
            this.P = file;
            ArrayList arrayList = r32Var2.e;
            ArrayList arrayList2 = r32Var2.f;
            ArrayList arrayList3 = r32Var2.e;
            arrayList.clear();
            File k = tc4.k(6);
            int i = 0;
            while (i < listFiles.length) {
                File file3 = listFiles[i];
                if (file3.getName().indexOf(46) == 0 || file3.equals(k)) {
                    r32Var = r32Var2;
                } else {
                    s32 s32Var = new s32();
                    s32Var.b = file3.getName();
                    s32Var.f = file3;
                    if (file3.isDirectory()) {
                        s32Var.a = R.drawable.files_folder;
                        s32Var.c = sc6.M0(2131750637, str);
                        r32Var = r32Var2;
                    } else {
                        this.O = true;
                        String name = file3.getName();
                        String[] split = name.split("\\.");
                        s32Var.d = split.length > 1 ? split[split.length - 1] : "?";
                        r32Var = r32Var2;
                        s32Var.c = gl.j0(file3.length(), false, false);
                        String lowerCase = name.toLowerCase();
                        if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif") || lowerCase.endsWith(".jpeg")) {
                            s32Var.e = file3.getAbsolutePath();
                        }
                    }
                    arrayList3.add(s32Var);
                }
                i++;
                r32Var2 = r32Var;
                str = null;
            }
            r32 r32Var3 = r32Var2;
            s32 s32Var2 = new s32();
            s32Var2.b = "..";
            if (arrayList2.size() > 0) {
                File file4 = ((q32) b00.g(1, arrayList2)).a;
                file2 = null;
                if (file4 == null) {
                    s32Var2.c = sc6.M0(2131750637, null);
                } else {
                    s32Var2.c = file4.toString();
                }
            } else {
                file2 = null;
                s32Var2.c = sc6.M0(2131750637, null);
            }
            s32Var2.a = R.drawable.files_folder;
            s32Var2.f = file2;
            arrayList3.add(0, s32Var2);
            if (this.P != null) {
                Collections.sort(r32Var3.e, new j32(this, (byte) 0));
            }
            Z();
            gl.y(n32Var);
            this.V = true;
            int topForScroll = getTopForScroll();
            r32Var3.f();
            this.F.g1(0, topForScroll);
            return true;
        } catch (Exception e) {
            W(e.getLocalizedMessage());
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0174, code lost:
    
        if (r4 == null) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S() {
        BufferedReader bufferedReader;
        s12 s12Var;
        int lastIndexOf;
        BufferedReader bufferedReader2 = null;
        this.P = null;
        this.O = false;
        this.w.e.clear();
        HashSet hashSet = new HashSet();
        if (Build.VERSION.SDK_INT >= 30) {
            Environment.isExternalStorageManager();
        }
        String path = Environment.getExternalStorageDirectory().getPath();
        String externalStorageState = Environment.getExternalStorageState();
        if (externalStorageState.equals("mounted") || externalStorageState.equals("mounted_ro")) {
            s32 s32Var = new s32();
            if (Environment.isExternalStorageRemovable()) {
                s32Var.b = sc6.M0(2131745560, null);
                s32Var.a = R.drawable.files_internal;
                s32Var.c = sc6.M0(2131750813, null);
            } else {
                s32Var.b = sc6.M0(2131748934, null);
                s32Var.a = R.drawable.files_storage;
                s32Var.c = sc6.M0(2131748936, null);
            }
            s32Var.f = Environment.getExternalStorageDirectory();
            this.w.e.add(s32Var);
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
                            if (g11.a) {
                                yc4.b(readLine);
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
                                    s32 s32Var2 = new s32();
                                    if (nextToken.toLowerCase().contains("sd")) {
                                        s32Var2.b = sc6.M0(2131745560, null);
                                    } else {
                                        s32Var2.b = sc6.M0(2131750812, null);
                                    }
                                    s32Var2.c = sc6.M0(2131750813, null);
                                    s32Var2.a = R.drawable.files_internal;
                                    s32Var2.f = new File(nextToken);
                                    this.w.e.add(s32Var2);
                                } catch (Exception e2) {
                                    yc4.g(e2, true);
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    yc4.g(e, true);
                }
                try {
                    break;
                } catch (Exception e4) {
                    yc4.g(e4, true);
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception e5) {
                        yc4.g(e5, true);
                    }
                }
                throw th;
            }
        }
        bufferedReader.close();
        try {
            File file = new File(a.b.getExternalFilesDir(null), "Telegram");
            if (file.exists()) {
                s32 s32Var3 = new s32();
                s32Var3.b = "Telegram";
                s32Var3.c = sc6.M0(2131754226, null);
                s32Var3.a = R.drawable.files_folder;
                s32Var3.f = file;
                this.w.e.add(s32Var3);
            }
        } catch (Exception e6) {
            yc4.g(e6, true);
        }
        if (!this.e0 && ((s12Var = this.b) == null || !s12Var.B1)) {
            s32 s32Var4 = new s32();
            s32Var4.b = sc6.M0(2131750437, null);
            s32Var4.c = sc6.M0(2131750430, null);
            s32Var4.a = R.drawable.files_gallery;
            s32Var4.f = null;
            this.w.e.add(s32Var4);
        }
        if (this.b0) {
            s32 s32Var5 = new s32();
            s32Var5.b = sc6.M0(2131753937, null);
            s32Var5.c = sc6.M0(2131748061, null);
            s32Var5.a = R.drawable.files_music;
            s32Var5.f = null;
            this.w.e.add(s32Var5);
        }
        if (!((ArrayList) this.w.h).isEmpty()) {
            this.O = true;
        }
        gl.y(this.r);
        this.V = true;
        this.w.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean T(View view, Object obj) {
        boolean z;
        boolean z2 = obj instanceof s32;
        ArrayList arrayList = this.T;
        s12 s12Var = this.b;
        HashMap hashMap = this.S;
        HashMap hashMap2 = this.U;
        boolean z3 = false;
        if (!z2) {
            if (obj instanceof y57) {
                y57 y57Var = (y57) obj;
                nh4 nh4Var = new nh4(y57Var.e1(), y57.B0(y57Var.k));
                if (hashMap2.containsKey(nh4Var)) {
                    hashMap2.remove(nh4Var);
                } else if (hashMap2.size() < 100) {
                    hashMap2.put(nh4Var, y57Var);
                    z3 = true;
                }
                z = z3;
                if (s12Var.B1) {
                }
            }
            return false;
        }
        s32 s32Var = (s32) obj;
        File file = s32Var.f;
        if (file != null && !file.isDirectory()) {
            String absolutePath = s32Var.f.getAbsolutePath();
            if (hashMap.containsKey(absolutePath)) {
                hashMap.remove(absolutePath);
                arrayList.remove(absolutePath);
                z = false;
            } else {
                if (!s32Var.f.canRead()) {
                    W(sc6.M0(2131754706, null));
                    return false;
                }
                if (this.a0 && s32Var.e == null) {
                    W(sc6.a0("PassportUploadNotImage", null, 2131747169, new Object[0]));
                    return false;
                }
                if ((s32Var.f.length() > 2097152000 && !pdc.h(pdc.t0).p()) || s32Var.f.length() > 4194304000L) {
                    o56 o56Var = new o56(6, pdc.t0, null, s12Var.c.getContext(), s12Var.Z1);
                    o56Var.I2 = true;
                    o56Var.x1();
                    o56Var.show();
                    return false;
                }
                if (this.W >= 0) {
                    int size = hashMap.size();
                    int i = this.W;
                    if (size >= i) {
                        W(sc6.a0("PassportUploadMaxReached", null, 2131747170, sc6.G(i, "Files", new Object[0])));
                        return false;
                    }
                }
                if ((!this.e0 || P(s32Var.f)) && s32Var.f.length() != 0) {
                    boolean z4 = s12Var.Q2;
                    hashMap.put(absolutePath, s32Var);
                    arrayList.add(absolutePath);
                    z = true;
                }
            }
            this.V = false;
            if (s12Var.B1) {
                if (view instanceof mha) {
                    ((mha) view).b(z, true);
                }
                s12Var.G1(z ? 1 : 2);
                return true;
            }
            if ((!hashMap.isEmpty() || !hashMap2.isEmpty()) && this.R != null && !this.L) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = hashMap2.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((y57) hashMap2.get((nh4) it.next()));
                }
                this.R.k(new ArrayList(arrayList), null, null, arrayList2, false, 0, 0L, false, 0L);
            }
            return true;
        }
        return false;
    }

    public final void U() {
        View m;
        r32 r32Var = this.x;
        r32Var.f.clear();
        ArrayList arrayList = r32Var.f;
        r32 r32Var2 = this.w;
        arrayList.addAll(r32Var2.f);
        ArrayList arrayList2 = r32Var.e;
        arrayList2.clear();
        arrayList2.addAll(r32Var2.e);
        ArrayList arrayList3 = (ArrayList) r32Var.h;
        arrayList3.clear();
        arrayList3.addAll((ArrayList) r32Var2.h);
        r32Var.f();
        n32 n32Var = this.s;
        n32Var.setVisibility(0);
        n32 n32Var2 = this.r;
        n32Var.setPadding(n32Var2.getPaddingLeft(), n32Var2.getPaddingTop(), n32Var2.getPaddingRight(), n32Var2.getPaddingBottom());
        v22 v22Var = this.F;
        int K0 = v22Var.K0();
        if (K0 < 0 || (m = v22Var.m(K0)) == null) {
            return;
        }
        this.y.g1(K0, m.getTop() - n32Var.getPaddingTop());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V(final int i) {
        n32 n32Var;
        final float M;
        ValueAnimator ofFloat;
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.n = i;
        int i2 = 0;
        while (true) {
            int childCount = getChildCount();
            n32Var = this.r;
            if (i2 >= childCount) {
                i2 = 0;
                break;
            } else if (getChildAt(i2) == n32Var) {
                break;
            } else {
                i2++;
            }
        }
        n32 n32Var2 = this.s;
        if (i == 1) {
            M = gl.M(150.0f);
            n32Var2.setAlpha(1.0f);
            n32Var2.setScaleX(1.0f);
            n32Var2.setScaleY(1.0f);
            n32Var2.setTranslationX(0.0f);
            removeView(n32Var2);
            addView(n32Var2, i2);
            n32Var2.setVisibility(0);
            n32Var.setTranslationX(M);
            n32Var.setAlpha(0.0f);
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.g0 = ofFloat;
        } else {
            M = gl.M(150.0f);
            n32Var.setAlpha(0.0f);
            n32Var.setScaleX(0.95f);
            n32Var.setScaleY(0.95f);
            n32Var2.setScaleX(1.0f);
            n32Var2.setScaleY(1.0f);
            n32Var2.setTranslationX(0.0f);
            n32Var2.setAlpha(1.0f);
            removeView(n32Var2);
            addView(n32Var2, i2 + 1);
            n32Var2.setVisibility(0);
            ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.g0 = ofFloat;
        }
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: k32
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                z32 z32Var = z32.this;
                n32 n32Var3 = z32Var.r;
                n32 n32Var4 = z32Var.s;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                byte b = i;
                float f = M * floatValue;
                if (b == 1) {
                    n32Var3.setTranslationX(f);
                    n32Var3.setAlpha(1.0f - floatValue);
                    n32Var3.invalidate();
                    n32Var4.setAlpha(floatValue);
                    float f2 = (floatValue * 0.05f) + 0.95f;
                    n32Var4.setScaleX(f2);
                    n32Var4.setScaleY(f2);
                    return;
                }
                n32Var4.setTranslationX(f);
                n32Var4.setAlpha(Math.max(0.0f, 1.0f - floatValue));
                n32Var4.invalidate();
                n32Var3.setAlpha(floatValue);
                float f3 = (floatValue * 0.05f) + 0.95f;
                n32Var3.setScaleX(f3);
                n32Var3.setScaleY(f3);
                n32Var4.invalidate();
            }
        });
        this.g0.addListener(new lb1((Object) this, (byte) 15));
        ValueAnimator valueAnimator2 = this.g0;
        if (i == 1) {
            valueAnimator2.setDuration(220L);
        } else {
            valueAnimator2.setDuration(200L);
        }
        this.g0.setInterpolator(t43.f);
        this.g0.start();
    }

    public final void W(String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
        String M0 = sc6.M0(R.string.AppName, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = str;
        b00.u(null, 2131747550, alertDialog$Builder, null);
    }

    public final void X() {
        r99 adapter = this.r.getAdapter();
        boolean z = true;
        y32 y32Var = this.E;
        if (adapter != y32Var ? this.w.b() != 1 : !(y32Var.s.isEmpty() && y32Var.Q.isEmpty())) {
            z = false;
        }
        this.M.setVisibility(z ? 0 : 8);
        Y();
    }

    public final void Y() {
        View childAt;
        m32 m32Var = this.M;
        if (m32Var.getVisibility() != 0 || (childAt = this.r.getChildAt(0)) == null) {
            return;
        }
        float translationY = m32Var.getTranslationY();
        this.N = (childAt.getTop() + (m32Var.getMeasuredHeight() - getMeasuredHeight())) / 2;
        m32Var.setTranslationY(translationY);
    }

    public final void Z() {
        r7 r7Var = this.G;
        if (r7Var == null || r7Var.w()) {
            return;
        }
        r7Var.setVisibility((this.O || this.w.f.isEmpty()) ? 0 : 8);
    }

    @Override // k12
    public final void d() {
        r7 r7Var = this.G;
        if (r7Var != null) {
            try {
                if (r7Var.getSearchField() != null) {
                    r7Var.getSearchField().setCursorColor(pqb.v0(pqb.j5, this.a));
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override // k12
    public int getButtonsHideOffset() {
        return gl.M(62.0f);
    }

    @Override // k12
    public int getCurrentItemTop() {
        n32 n32Var = this.r;
        if (n32Var.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 0;
        View childAt = n32Var.getChildAt(0);
        v89 v89Var = (v89) n32Var.H(childAt);
        int y = ((((int) childAt.getY()) - gl.m) - gl.M(4.0f)) - gl.M(8.0f);
        if (y > 0 && v89Var != null && v89Var.b() == 0) {
            i = y;
        }
        if (y < 0 || v89Var == null || v89Var.b() != 0) {
            y = i;
        }
        return gl.M(13.0f) + y;
    }

    @Override // k12
    public int getFirstOffset() {
        return gl.M(5.0f) + getListTopPadding();
    }

    @Override // k12
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    @Override // k12
    public int getSelectedItemsCount() {
        return this.U.size() + this.S.size();
    }

    @Override // k12
    public ArrayList<prb> getThemeDescriptions() {
        ArrayList<prb> arrayList = new ArrayList<>();
        arrayList.add(new prb(this.G.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.j5));
        int i = pqb.A5;
        n32 n32Var = this.r;
        arrayList.add(new prb(n32Var, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(n32Var, 32, new Class[]{efa.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.b7));
        arrayList.add(new prb(n32Var, 48, new Class[]{efa.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.a7));
        arrayList.add(new prb(n32Var, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.i6));
        arrayList.add(new prb(n32Var, 0, new Class[]{View.class}, pqb.j0, (Drawable[]) null, (orb) null, pqb.d7));
        arrayList.add(new prb(n32Var, 4, new Class[]{mha.class}, new String[]{"nameTextView"}, (Drawable[]) null, (orb) null, pqb.G6));
        arrayList.add(new prb(n32Var, 4, new Class[]{mha.class}, new String[]{"dateTextView"}, (Drawable[]) null, (orb) null, pqb.A6));
        arrayList.add(new prb(n32Var, TLObject.FLAG_13, new Class[]{mha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.i7));
        arrayList.add(new prb(n32Var, TLObject.FLAG_14, new Class[]{mha.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, pqb.k7));
        arrayList.add(new prb(n32Var, 8, new Class[]{mha.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (orb) null, pqb.qj));
        arrayList.add(new prb(n32Var, 40, new Class[]{mha.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (orb) null, pqb.rj));
        arrayList.add(new prb(n32Var, 4, new Class[]{mha.class}, new String[]{"extTextView"}, (Drawable[]) null, (orb) null, pqb.sj));
        return arrayList;
    }

    @Override // k12
    public final int j() {
        return 1;
    }

    @Override // k12
    public final boolean k() {
        r32 r32Var = this.w;
        if (r32Var.f.size() <= 0) {
            return false;
        }
        U();
        q32 q32Var = (q32) me4.l(1, r32Var.f);
        this.b.U2.setTitle(q32Var.b);
        int topForScroll = getTopForScroll();
        File file = q32Var.a;
        if (file != null) {
            R(file);
        } else {
            S();
        }
        Z();
        this.F.g1(0, topForScroll);
        V(2);
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Y();
    }

    @Override // k12
    public final void p() {
        try {
            if (this.Q) {
                a.b.unregisterReceiver(this.f0);
                this.Q = false;
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        this.b.U2.o(true);
        r6 u = this.b.U2.u();
        u.removeView(this.H);
        u.removeView(this.G);
    }

    public void setCanSelectOnlyImageFiles(boolean z) {
        this.a0 = z;
    }

    public void setDelegate(p32 p32Var) {
        this.R = p32Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.W = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }

    @Override // k12
    public final void v() {
        this.H.setVisibility(8);
        this.G.setVisibility(8);
    }

    @Override // k12
    public final void x(int i) {
        if (i == 6) {
            kha.I0 = !kha.I0;
            SharedPreferences.Editor edit = ce7.e1().edit();
            edit.putBoolean("sortFilesByName", kha.I0);
            edit.apply();
            this.d0 = kha.I0;
            r32 r32Var = this.w;
            Collections.sort((ArrayList) r32Var.h, new j32(this, (byte) 1));
            if (this.P != null) {
                Collections.sort(r32Var.e, new j32(this, (byte) 0));
            }
            r32Var.f();
            this.H.setIcon(this.d0 ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
        }
    }
}
