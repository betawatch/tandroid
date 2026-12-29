// default package

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicBrowserService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zhe {
    public static volatile zhe p;
    public final Context a;
    public final d57 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final sp6 h = new sp6();
    public final sp6 i = new sp6();
    public final sp6 j = new sp6();
    public final sp6 k = new sp6();
    public final sp6 l = new sp6();
    public final ArrayList o = new ArrayList();

    public zhe(Context context) {
        this.a = context;
        int i = t9f.w0;
        this.c = i;
        this.d = nm.e1(mk7.w1(i).c4, "auto_lastSelectedDialog", 0L);
        d57 d57Var = new d57(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = d57Var;
        q47 q47Var = (q47) d57Var.b;
        q47Var.a.setFlags(3);
        d57Var.h0(new jr7(this, (byte) 1), null);
        q47Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, (Class<?>) LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        q47Var.a.setExtras(bundle);
        d57Var.f0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var != null) {
            r3 = MediaController.x().G() ? 2477828L : 2477830L;
            if (dc7Var.W3()) {
                r3 |= 48;
            }
        }
        d57Var.k0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        d57Var.p0(apa.J0 ? 1 : 0);
        ex7.e().a(new lx2(this, (byte) 5), ex7.l4);
    }

    public static zhe a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (zhe.class) {
                if (p == null) {
                    p = new zhe(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (apa.q.length() <= 0) {
            return false;
        }
        if (apa.v) {
            return true;
        }
        return !(apa.w == 0 || (i = apa.z) == 0 || i + apa.w > elapsedRealtime) || elapsedRealtime + 5 < apa.z;
    }

    public final void c(String str, b96 b96Var) {
        long j;
        if (!this.e) {
            this.o.add(new yhe(str, b96Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            cn7 c0 = cn7.c0(i);
            c0.a.b(new n19(this, c0, i, (byte) 26));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                ug4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new bfb((Object) this, (Object) b96Var, (Object) str, (byte) 10), j);
                return;
            } else {
                ((MediaBrowserService.Result) b96Var.b).sendResult(d(str));
            }
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) b96Var.b).sendResult(d(str));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
    
        if ((r0 instanceof org.telegram.tgnet.TLRPC.TL_fileLocationUnavailable) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0084, code lost:
    
        if ((r0 instanceof org.telegram.tgnet.TLRPC.TL_fileLocationUnavailable) == false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList d(String str) {
        long j;
        TLRPC.FileLocation fileLocation;
        TLRPC.FileLocation fileLocation2;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if ("__ROOT__".equals(str)) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = this.g;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                long longValue = ((Long) arrayList2.get(i2)).longValue();
                MediaDescription.Builder mediaId = new MediaDescription.Builder().setMediaId("__CHAT_" + longValue);
                Bitmap bitmap = null;
                if (gj3.D(longValue)) {
                    k2d k2dVar = (k2d) this.h.f(longValue);
                    if (k2dVar != null) {
                        mediaId.setTitle(jx2.m(i, k2dVar.first_name, k2dVar.last_name));
                        TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
                        if (userProfilePhoto != null) {
                            fileLocation2 = userProfilePhoto.photo_small;
                        }
                    } else {
                        mediaId.setTitle("DELETED USER");
                    }
                    fileLocation2 = null;
                } else {
                    bxb bxbVar = (bxb) this.i.f(-longValue);
                    if (bxbVar != null) {
                        mediaId.setTitle(bxbVar.title);
                        TLRPC.ChatPhoto chatPhoto = bxbVar.photo;
                        if (chatPhoto != null) {
                            fileLocation2 = chatPhoto.photo_small;
                        }
                    } else {
                        mediaId.setTitle("DELETED CHAT");
                    }
                    fileLocation = null;
                    if (fileLocation != null) {
                        pg4.I(this.c);
                        File M = pg4.M(fileLocation, null, true, true);
                        try {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inSampleSize = 2;
                            Bitmap decodeFile = BitmapFactory.decodeFile(M.toString(), options);
                            if (decodeFile != null) {
                                Bitmap createBitmap = Bitmap.createBitmap(decodeFile.getWidth(), decodeFile.getHeight(), Bitmap.Config.ARGB_8888);
                                createBitmap.eraseColor(i);
                                Canvas canvas = new Canvas(createBitmap);
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                BitmapShader bitmapShader = new BitmapShader(decodeFile, tileMode, tileMode);
                                if (this.m == null) {
                                    this.m = new Paint(1);
                                    this.n = new RectF();
                                }
                                this.m.setShader(bitmapShader);
                                this.n.set(0.0f, 0.0f, decodeFile.getWidth(), decodeFile.getHeight());
                                canvas.drawRoundRect(this.n, decodeFile.getWidth(), decodeFile.getHeight(), this.m);
                                bitmap = createBitmap;
                            }
                        } catch (Throwable th) {
                            ug4.g(th, true);
                        }
                        if (bitmap != null) {
                            mediaId.setIconBitmap(bitmap);
                        }
                    }
                    if (fileLocation != null || bitmap == null) {
                        mediaId.setIconUri(Uri.parse("android.resource://" + this.a.getPackageName() + "/drawable/contact_blue"));
                    }
                    arrayList.add(new MediaBrowser.MediaItem(mediaId.build(), 1));
                    i2++;
                    i = 0;
                }
                fileLocation = fileLocation2;
                if (fileLocation != null) {
                }
                if (fileLocation != null) {
                }
                mediaId.setIconUri(Uri.parse("android.resource://" + this.a.getPackageName() + "/drawable/contact_blue"));
                arrayList.add(new MediaBrowser.MediaItem(mediaId.build(), 1));
                i2++;
                i = 0;
            }
        } else if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.replace("__CHAT_", ""));
            } catch (Exception e) {
                ug4.g(e, true);
                j = 0;
            }
            ArrayList arrayList3 = (ArrayList) this.j.f(j);
            if (arrayList3 != null) {
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    dc7 dc7Var = (dc7) arrayList3.get(i3);
                    MediaDescription.Builder mediaId2 = new MediaDescription.Builder().setMediaId(j + "_" + i3);
                    mediaId2.setTitle(dc7Var.D1(true));
                    mediaId2.setSubtitle(dc7Var.B1(true));
                    arrayList.add(new MediaBrowser.MediaItem(mediaId2.build(), 2));
                }
            }
        }
        return arrayList;
    }

    public final void e(Runnable runnable, long j) {
        sp6 sp6Var = this.l;
        ArrayList arrayList = (ArrayList) sp6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        sp6Var.k(j, arrayList2);
        int i = this.c;
        cn7 c0 = cn7.c0(i);
        c0.a.b(new ef7((Object) this, (Object) c0, j, i, (byte) 19));
    }

    public final void f() {
        int i = apa.O0;
        this.b.m0(i != 1 ? i != 2 ? 0 : 1 : 2);
    }
}
