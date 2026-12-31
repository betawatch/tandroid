// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wg2 implements RemoteViewsService.RemoteViewsFactory {
    public ArrayList a;
    public Context b;
    public int c;
    public l5 d;
    public Paint e;
    public RectF f;
    public bm6 g;
    public bm6 h;
    public boolean i;

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final int getCount() {
        if (this.i) {
            return 1;
        }
        return this.a.size() + 1;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final RemoteViews getLoadingView() {
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:117|(1:119)(2:128|(1:130)(9:131|(1:133)(1:135)|134|121|122|123|124|99|100))|120|121|122|123|124|99|100) */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x03dc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x03dd, code lost:
    
        qe4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x028e, code lost:
    
        if ((r0 instanceof pac) == false) goto L110;
     */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x05af  */
    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RemoteViews getViewAt(int i) {
        iqb iqbVar;
        s8d s8dVar;
        TLRPC.FileLocation fileLocation;
        String str;
        TLRPC.FileLocation fileLocation2;
        wsb wsbVar;
        boolean z;
        Bitmap decodeFile;
        z77 z77Var;
        qub qubVar;
        int i2;
        int i3;
        int i4;
        iqb O0;
        s8d s8dVar2;
        CharSequence charSequence;
        SpannableStringBuilder valueOf;
        char c;
        char c2;
        String charSequence2;
        char c3;
        char c4;
        SpannableStringBuilder spannableStringBuilder;
        CharSequence charSequence3;
        CharSequence charSequence4;
        nd0 nd0Var;
        q9d q9dVar;
        ArrayList arrayList = this.a;
        Context context = this.b;
        l5 l5Var = this.d;
        if (this.i) {
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.widget_deleted);
            remoteViews.setTextViewText(R.id.widget_deleted_text, rf6.M0(2131742183, null));
            return remoteViews;
        }
        if (i >= arrayList.size()) {
            RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.widget_edititem);
            remoteViews2.setTextViewText(R.id.widget_edititem_text, rf6.M0(2131743670, null));
            Bundle bundle = new Bundle();
            bundle.putInt("appWidgetId", this.c);
            bundle.putInt("appWidgetType", 0);
            bundle.putInt("currentAccount", l5Var.a);
            Intent intent = new Intent();
            intent.putExtras(bundle);
            remoteViews2.setOnClickFillInIntent(R.id.widget_edititem, intent);
            return remoteViews2;
        }
        Long l = (Long) arrayList.get(i);
        CharSequence charSequence5 = "";
        if (nth.D(l.longValue())) {
            s8dVar = gg7.w1(l5Var.a).b2(l);
            if (s8dVar != null) {
                str = iif.D(s8dVar) ? rf6.M0(2131745430, null) : iif.B(s8dVar) ? rf6.M0(2131745795, null) : iif.z(s8dVar) ? rf6.M0(2131748970, null) : uv2.m(0, s8dVar.first_name, s8dVar.last_name);
                if (iif.B(s8dVar) || iif.D(s8dVar) || (q9dVar = s8dVar.photo) == null || (fileLocation = q9dVar.photo_small) == null || fileLocation.volume_id == 0 || fileLocation.local_id == 0) {
                    iqbVar = null;
                    fileLocation = null;
                } else {
                    iqbVar = null;
                }
            } else {
                iqbVar = null;
                fileLocation = null;
                str = "";
            }
        } else {
            int i5 = l5Var.a;
            int i6 = l5Var.a;
            iqb O02 = gg7.w1(i5).O0(Long.valueOf(-l.longValue()));
            if (O02 != null) {
                if (gd2.p0(O02)) {
                    String i7 = xq4.i(i6, O02, false);
                    iqb O03 = gg7.w1(i6).O0(Long.valueOf(O02.linked_monoforum_id));
                    if (O03 == null || (wsbVar = O03.photo) == null || (fileLocation2 = wsbVar.photo_small) == null || fileLocation2.volume_id == 0 || fileLocation2.local_id == 0) {
                        fileLocation2 = null;
                    }
                    fileLocation = fileLocation2;
                    str = i7;
                } else {
                    str = O02.title;
                    wsb wsbVar2 = O02.photo;
                    if (wsbVar2 == null || (fileLocation = wsbVar2.photo_small) == null || fileLocation.volume_id == 0 || fileLocation.local_id == 0) {
                        iqbVar = O02;
                        s8dVar = null;
                        fileLocation = null;
                    }
                }
                iqbVar = O02;
                s8dVar = null;
            } else {
                iqbVar = O02;
                s8dVar = null;
                fileLocation = null;
                str = "";
            }
        }
        RemoteViews remoteViews3 = new RemoteViews(context.getPackageName(), R.layout.shortcut_widget_item);
        remoteViews3.setTextViewText(R.id.shortcut_widget_item_text, str);
        if (fileLocation != null) {
            try {
                le4.I(zhf.w0);
                decodeFile = BitmapFactory.decodeFile(le4.M(fileLocation, null, true, true).toString());
            } catch (Throwable th) {
                th = th;
                z = true;
                qe4.g(th, z);
                z77Var = (z77) this.h.f(l.longValue());
                qubVar = (qub) this.g.f(l.longValue());
                if (z77Var != null) {
                }
                if (qubVar != null) {
                }
                i3 = 0;
                remoteViews3.setViewVisibility(R.id.shortcut_widget_item_badge, 8);
                Bundle bundle2 = new Bundle();
                if (nth.D(l.longValue())) {
                }
                bundle2.putInt("currentAccount", l5Var.a);
                Intent intent2 = new Intent();
                intent2.putExtras(bundle2);
                remoteViews3.setOnClickFillInIntent(R.id.shortcut_widget_item, intent2);
                remoteViews3.setViewVisibility(R.id.shortcut_widget_item_divider, i == getCount() ? 8 : i3);
                return remoteViews3;
            }
        } else {
            decodeFile = null;
        }
        try {
            int M = pm.M(48.0f);
            Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
            createBitmap.eraseColor(0);
            Canvas canvas = new Canvas(createBitmap);
            if (decodeFile == null) {
                if (s8dVar != null) {
                    nd0Var = new nd0(0, s8dVar);
                    if (iif.B(s8dVar)) {
                        nd0Var.f(12);
                    } else if (iif.D(s8dVar)) {
                        nd0Var.f(1);
                    }
                } else {
                    nd0Var = new nd0((wue) null);
                    int i8 = l5Var.a;
                    nd0Var.o(iqbVar);
                }
                nd0Var.setBounds(0, 0, M, M);
                nd0Var.draw(canvas);
            } else {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(decodeFile, tileMode, tileMode);
                if (this.e == null) {
                    this.e = new Paint(1);
                    this.f = new RectF();
                }
                float width = M / decodeFile.getWidth();
                canvas.save();
                canvas.scale(width, width);
                this.e.setShader(bitmapShader);
                this.f.set(0.0f, 0.0f, decodeFile.getWidth(), decodeFile.getHeight());
                canvas.drawRoundRect(this.f, decodeFile.getWidth(), decodeFile.getHeight(), this.e);
                canvas.restore();
            }
            canvas.setBitmap(null);
            remoteViews3.setImageViewBitmap(R.id.shortcut_widget_item_avatar, createBitmap);
        } catch (Throwable th2) {
            th = th2;
            z = true;
            qe4.g(th, z);
            z77Var = (z77) this.h.f(l.longValue());
            qubVar = (qub) this.g.f(l.longValue());
            if (z77Var != null) {
            }
            if (qubVar != null) {
            }
            i3 = 0;
            remoteViews3.setViewVisibility(R.id.shortcut_widget_item_badge, 8);
            Bundle bundle22 = new Bundle();
            if (nth.D(l.longValue())) {
            }
            bundle22.putInt("currentAccount", l5Var.a);
            Intent intent22 = new Intent();
            intent22.putExtras(bundle22);
            remoteViews3.setOnClickFillInIntent(R.id.shortcut_widget_item, intent22);
            remoteViews3.setViewVisibility(R.id.shortcut_widget_item_divider, i == getCount() ? 8 : i3);
            return remoteViews3;
        }
        z77Var = (z77) this.h.f(l.longValue());
        qubVar = (qub) this.g.f(l.longValue());
        if (z77Var != null) {
            long d1 = z77Var.d1();
            if (nth.D(d1)) {
                s8dVar2 = gg7.w1(l5Var.a).b2(Long.valueOf(d1));
                O0 = null;
            } else {
                O0 = gg7.w1(l5Var.a).O0(Long.valueOf(-d1));
                s8dVar2 = null;
            }
            int color = context.getResources().getColor(R.color.widget_text);
            if (z77Var.k instanceof whc) {
                if (gd2.T(iqbVar)) {
                    gac gacVar = z77Var.k.action;
                    charSequence4 = charSequence5;
                    if (!(gacVar instanceof bcc)) {
                        charSequence4 = charSequence5;
                    }
                    color = context.getResources().getColor(R.color.widget_action_text);
                    charSequence3 = charSequence4;
                }
                charSequence4 = z77Var.v;
                color = context.getResources().getColor(R.color.widget_action_text);
                charSequence3 = charSequence4;
            } else {
                String str2 = "🎧 ";
                if (iqbVar == null || O0 != null || (gd2.T(iqbVar) && !gd2.n0(iqbVar))) {
                    fac facVar = z77Var.k;
                    mfc mfcVar = facVar.media;
                    if ((mfcVar instanceof fgc) && (mfcVar.photo instanceof TLRPC.TL_photoEmpty) && mfcVar.ttl_seconds != 0) {
                        charSequence3 = rf6.M0(2131753900, null);
                    } else if ((mfcVar instanceof rfc) && (mfcVar.document instanceof TLRPC.TL_documentEmpty) && mfcVar.ttl_seconds != 0) {
                        charSequence3 = rf6.M0(2131753885, null);
                    } else if (z77Var.z != null) {
                        if (z77.Z4(facVar)) {
                            str2 = "📹 ";
                        } else if (z77.f5(z77Var.k)) {
                            str2 = "🎤 ";
                        } else if (!z77Var.W3()) {
                            str2 = z77.f4(z77Var.k) ? "🖼 " : "📎 ";
                        }
                        charSequence3 = str2 + ((Object) z77Var.z);
                    } else {
                        if (mfcVar instanceof hgc) {
                            charSequence = "📊 " + ((hgc) mfcVar).poll.question.text;
                        } else if (mfcVar instanceof wfc) {
                            charSequence = "🎮 " + z77Var.k.media.game.title;
                        } else if (z77Var.D == 14) {
                            charSequence = zo6.p("🎧 ", z77Var.B1(true), " - ", z77Var.D1(true));
                        } else {
                            charSequence = z77Var.v;
                            pm.z1(charSequence, z77Var.b2, null);
                        }
                        CharSequence charSequence6 = charSequence;
                        charSequence3 = charSequence6;
                        if (z77Var.k.media != null) {
                            charSequence3 = charSequence6;
                            if (!z77Var.T3()) {
                                color = context.getResources().getColor(R.color.widget_action_text);
                                charSequence3 = charSequence6;
                            }
                        }
                    }
                } else {
                    String M0 = z77Var.c4() ? rf6.M0(2131750383, null) : s8dVar2 != null ? iif.k(s8dVar2, true).replace("\n", "") : "DELETED";
                    CharSequence charSequence7 = z77Var.z;
                    try {
                        if (charSequence7 != null) {
                            String charSequence8 = charSequence7.toString();
                            if (charSequence8.length() > 150) {
                                charSequence8 = charSequence8.substring(0, ws7.f2);
                            }
                            if (z77.Z4(z77Var.k)) {
                                str2 = "📹 ";
                            } else if (z77.f5(z77Var.k)) {
                                str2 = "🎤 ";
                            } else if (!z77Var.W3()) {
                                str2 = z77.f4(z77Var.k) ? "🖼 " : "📎 ";
                            }
                            valueOf = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", str2 + charSequence8.replace('\n', ' '), M0));
                        } else if (z77Var.k.media == null || z77Var.T3()) {
                            String str3 = z77Var.k.message;
                            if (str3 != null) {
                                if (str3.length() > 150) {
                                    c = 0;
                                    str3 = str3.substring(0, ws7.f2);
                                } else {
                                    c = 0;
                                }
                                Object[] objArr = new Object[2];
                                objArr[c] = str3.replace('\n', ' ').trim();
                                objArr[1] = M0;
                                valueOf = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr));
                            } else {
                                valueOf = SpannableStringBuilder.valueOf("");
                            }
                        } else {
                            color = context.getResources().getColor(R.color.widget_action_text);
                            mfc mfcVar2 = z77Var.k.media;
                            if (mfcVar2 instanceof hgc) {
                                charSequence2 = zo6.o("📊 \u2068", ((hgc) mfcVar2).poll.question.text, "\u2069");
                            } else if (mfcVar2 instanceof wfc) {
                                charSequence2 = zo6.o("🎮 \u2068", mfcVar2.game.title, "\u2069");
                            } else {
                                if (z77Var.D == 14) {
                                    c2 = 1;
                                    charSequence2 = c50.j("🎧 \u2068", z77Var.B1(true), " - ", z77Var.D1(true), "\u2069");
                                } else {
                                    c2 = 1;
                                    charSequence2 = z77Var.v.toString();
                                }
                                c3 = ' ';
                                c4 = '\n';
                                String replace = charSequence2.replace(c4, c3);
                                Object[] objArr2 = new Object[2];
                                objArr2[0] = replace;
                                objArr2[c2] = M0;
                                SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr2));
                                valueOf2.setSpan(new nq4(ave.i9, null), M0.length() + 2, valueOf2.length(), 33);
                                spannableStringBuilder = valueOf2;
                                spannableStringBuilder.setSpan(new nq4(ave.e9, null), 0, M0.length() + 1, 33);
                                charSequence3 = spannableStringBuilder;
                            }
                            c3 = ' ';
                            c4 = '\n';
                            c2 = 1;
                            String replace2 = charSequence2.replace(c4, c3);
                            Object[] objArr22 = new Object[2];
                            objArr22[0] = replace2;
                            objArr22[c2] = M0;
                            SpannableStringBuilder valueOf22 = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr22));
                            valueOf22.setSpan(new nq4(ave.i9, null), M0.length() + 2, valueOf22.length(), 33);
                            spannableStringBuilder = valueOf22;
                            spannableStringBuilder.setSpan(new nq4(ave.e9, null), 0, M0.length() + 1, 33);
                            charSequence3 = spannableStringBuilder;
                        }
                        spannableStringBuilder.setSpan(new nq4(ave.e9, null), 0, M0.length() + 1, 33);
                        charSequence3 = spannableStringBuilder;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        charSequence3 = spannableStringBuilder;
                    }
                    spannableStringBuilder = valueOf;
                }
            }
            remoteViews3.setTextViewText(R.id.shortcut_widget_item_time, rf6.e1(z77Var.k.date));
            remoteViews3.setTextViewText(R.id.shortcut_widget_item_message, charSequence3.toString());
            remoteViews3.setTextColor(R.id.shortcut_widget_item_message, color);
        } else {
            if (qubVar == null || (i2 = qubVar.last_message_date) == 0) {
                remoteViews3.setTextViewText(R.id.shortcut_widget_item_time, "");
            } else {
                remoteViews3.setTextViewText(R.id.shortcut_widget_item_time, rf6.e1(i2));
            }
            remoteViews3.setTextViewText(R.id.shortcut_widget_item_message, "");
        }
        if (qubVar != null || (i4 = qubVar.unread_count) <= 0) {
            i3 = 0;
            remoteViews3.setViewVisibility(R.id.shortcut_widget_item_badge, 8);
        } else {
            i3 = 0;
            remoteViews3.setTextViewText(R.id.shortcut_widget_item_badge, String.format("%d", Integer.valueOf(i4)));
            remoteViews3.setViewVisibility(R.id.shortcut_widget_item_badge, 0);
            if (gg7.w1(l5Var.a).t2(qubVar.id, 0L, null)) {
                remoteViews3.setInt(R.id.shortcut_widget_item_badge, "setBackgroundResource", R.drawable.widget_badge_muted_background);
            } else {
                remoteViews3.setInt(R.id.shortcut_widget_item_badge, "setBackgroundResource", R.drawable.widget_badge_background);
            }
        }
        Bundle bundle222 = new Bundle();
        if (nth.D(l.longValue())) {
            bundle222.putLong("userId", l.longValue());
        } else {
            bundle222.putLong("chatId", -l.longValue());
        }
        bundle222.putInt("currentAccount", l5Var.a);
        Intent intent222 = new Intent();
        intent222.putExtras(bundle222);
        remoteViews3.setOnClickFillInIntent(R.id.shortcut_widget_item, intent222);
        remoteViews3.setViewVisibility(R.id.shortcut_widget_item_divider, i == getCount() ? 8 : i3);
        return remoteViews3;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final int getViewTypeCount() {
        return 2;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onCreate() {
        a.v();
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onDataSetChanged() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        bm6 bm6Var = this.h;
        bm6Var.b();
        l5 l5Var = this.d;
        if (l5Var != null) {
            int i = l5Var.a;
            if (zhf.h(i).o()) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                bm6 bm6Var2 = new bm6();
                wi7 c0 = wi7.c0(i);
                int i2 = this.c;
                bm6 bm6Var3 = this.g;
                CountDownLatch countDownLatch = new CountDownLatch(1);
                c0.a.b(new ei7(c0, i2, arrayList, 0, bm6Var3, bm6Var2, arrayList3, arrayList2, countDownLatch));
                try {
                    countDownLatch.await();
                } catch (Exception e) {
                    c0.p(e, true);
                }
                gg7.w1(i).o4(arrayList2, true);
                gg7.w1(i).h4(arrayList3, true);
                bm6Var.b();
                int m = bm6Var2.m();
                for (int i3 = 0; i3 < m; i3++) {
                    bm6Var.k(bm6Var2.j(i3), new z77(l5Var.a, (fac) bm6Var2.n(i3), (bm6) null, (bm6) null, false, true));
                }
            }
        }
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onDestroy() {
    }
}
