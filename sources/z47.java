// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class z47 extends y34 {
    public boolean A0;
    public TextureView B0;
    public boolean C0;
    public int D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public final SparseIntArray H0;
    public final x47 I0;
    public q47 J0;
    public q47 K0;
    public q47 L0;
    public q47 M0;
    public q47 N0;
    public q47 O0;
    public q47 P0;
    public q47 Q0;
    public final t47 v0;
    public final u47 w0;
    public final ArrayList x0;
    public final i57 y0;
    public boolean z0;

    public z47(Context context, PointF pointF, ArrayList arrayList, kn0 kn0Var, boolean z, j20 j20Var) {
        super(context, pointF);
        zu4 zu4Var;
        a9c a9cVar;
        a9c ogcVar;
        Boolean C;
        cec cecVar;
        ylc ylcVar;
        this.x0 = new ArrayList();
        byte b = 1;
        this.D0 = 1;
        this.E0 = 1;
        this.F0 = true;
        this.G0 = eve.I.o();
        this.H0 = new SparseIntArray();
        j08 j08Var = (j08) this;
        this.I0 = new x47(j08Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            n57 n57Var = (n57) arrayList.get(i);
            a9c a9cVar2 = n57Var.k;
            int i2 = a9cVar2.date;
            if (a9cVar2 instanceof lgc) {
                ogcVar = new lgc();
            } else if (a9cVar2 instanceof ogc) {
                ogcVar = new ogc();
            } else {
                a9cVar = a9cVar2;
                C = s5b.C(n57Var);
                if (C != null && C.booleanValue() && (cecVar = a9cVar.fwd_from) != null && (ylcVar = cecVar.from_id) != null) {
                    a9cVar.from_id = ylcVar;
                    a9cVar.peer_id = ylcVar;
                    a9cVar.flags &= -5;
                    a9cVar.fwd_from = null;
                }
                a9cVar.voiceTranscriptionOpen = false;
                int i3 = n57Var.K1;
                n57 n57Var2 = new n57(i3, a9cVar, n57Var.C, rd7.w1(i3).d, rd7.w1(n57Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                n57Var2.b6();
                this.x0.add(n57Var2);
            }
            ogcVar.id = a9cVar2.id;
            ogcVar.from_id = a9cVar2.from_id;
            ogcVar.peer_id = a9cVar2.peer_id;
            ogcVar.date = a9cVar2.date;
            ogcVar.expire_date = a9cVar2.expire_date;
            ogcVar.action = a9cVar2.action;
            ogcVar.message = a9cVar2.message;
            ogcVar.media = a9cVar2.media;
            ogcVar.flags = a9cVar2.flags;
            ogcVar.flags2 = a9cVar2.flags2;
            ogcVar.rich_message = a9cVar2.rich_message;
            ogcVar.translatedRichMessage = a9cVar2.translatedRichMessage;
            ogcVar.mentioned = a9cVar2.mentioned;
            ogcVar.media_unread = a9cVar2.media_unread;
            ogcVar.out = a9cVar2.out;
            ogcVar.unread = a9cVar2.unread;
            ogcVar.entities = a9cVar2.entities;
            ogcVar.via_bot_name = a9cVar2.via_bot_name;
            ogcVar.reply_markup = a9cVar2.reply_markup;
            ogcVar.views = a9cVar2.views;
            ogcVar.forwards = a9cVar2.forwards;
            ogcVar.replies = a9cVar2.replies;
            ogcVar.edit_date = a9cVar2.edit_date;
            ogcVar.silent = a9cVar2.silent;
            ogcVar.post = a9cVar2.post;
            ogcVar.from_scheduled = a9cVar2.from_scheduled;
            ogcVar.legacy = a9cVar2.legacy;
            ogcVar.edit_hide = a9cVar2.edit_hide;
            ogcVar.pinned = a9cVar2.pinned;
            ogcVar.fwd_from = a9cVar2.fwd_from;
            ogcVar.via_bot_id = a9cVar2.via_bot_id;
            ogcVar.reply_to = a9cVar2.reply_to;
            ogcVar.post_author = a9cVar2.post_author;
            ogcVar.grouped_id = a9cVar2.grouped_id;
            ogcVar.reactions = a9cVar2.reactions;
            ogcVar.restriction_reason = a9cVar2.restriction_reason;
            ogcVar.ttl_period = a9cVar2.ttl_period;
            ogcVar.noforwards = a9cVar2.noforwards;
            ogcVar.invert_media = a9cVar2.invert_media;
            ogcVar.send_state = a9cVar2.send_state;
            ogcVar.fwd_msg_id = a9cVar2.fwd_msg_id;
            ogcVar.attachPath = a9cVar2.attachPath;
            ogcVar.params = a9cVar2.params;
            ogcVar.random_id = a9cVar2.random_id;
            ogcVar.local_id = a9cVar2.local_id;
            ogcVar.dialog_id = a9cVar2.dialog_id;
            ogcVar.ttl = a9cVar2.ttl;
            ogcVar.destroyTime = a9cVar2.destroyTime;
            ogcVar.destroyTimeMillis = a9cVar2.destroyTimeMillis;
            ogcVar.layer = a9cVar2.layer;
            ogcVar.seq_in = a9cVar2.seq_in;
            ogcVar.seq_out = a9cVar2.seq_out;
            ogcVar.with_my_score = a9cVar2.with_my_score;
            ogcVar.replyMessage = a9cVar2.replyMessage;
            ogcVar.reqId = a9cVar2.reqId;
            ogcVar.realId = a9cVar2.realId;
            ogcVar.stickerVerified = a9cVar2.stickerVerified;
            ogcVar.isThreadMessage = a9cVar2.isThreadMessage;
            ogcVar.voiceTranscription = a9cVar2.voiceTranscription;
            ogcVar.voiceTranscriptionOpen = a9cVar2.voiceTranscriptionOpen;
            ogcVar.voiceTranscriptionRated = a9cVar2.voiceTranscriptionRated;
            ogcVar.voiceTranscriptionFinal = a9cVar2.voiceTranscriptionFinal;
            ogcVar.voiceTranscriptionForce = a9cVar2.voiceTranscriptionForce;
            ogcVar.voiceTranscriptionId = a9cVar2.voiceTranscriptionId;
            ogcVar.premiumEffectWasPlayed = a9cVar2.premiumEffectWasPlayed;
            ogcVar.originalLanguage = a9cVar2.originalLanguage;
            ogcVar.translatedToLanguage = a9cVar2.translatedToLanguage;
            ogcVar.translatedText = a9cVar2.translatedText;
            ogcVar.replyStory = a9cVar2.replyStory;
            a9cVar = ogcVar;
            C = s5b.C(n57Var);
            if (C != null) {
                a9cVar.from_id = ylcVar;
                a9cVar.peer_id = ylcVar;
                a9cVar.flags &= -5;
                a9cVar.fwd_from = null;
            }
            a9cVar.voiceTranscriptionOpen = false;
            int i32 = n57Var.K1;
            n57 n57Var22 = new n57(i32, a9cVar, n57Var.C, rd7.w1(i32).d, rd7.w1(n57Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            n57Var22.b6();
            this.x0.add(n57Var22);
        }
        this.y0 = null;
        if (this.x0.size() > 1) {
            i57 i57Var = new i57();
            this.y0 = i57Var;
            i57Var.d.addAll(this.x0);
            i57Var.a = ((n57) this.x0.get(0)).h1();
            i57Var.a();
        }
        t47 t47Var = new t47(j08Var, context);
        this.v0 = t47Var;
        addView(t47Var, f2i.c(-1.0f, -1));
        u47 u47Var = new u47(j08Var, context, this.I0);
        this.w0 = u47Var;
        u47Var.setAdapter(new w47(j08Var, context, kn0Var, j20Var, z));
        qv qvVar = new qv(j08Var, b);
        qvVar.O = new rv(j08Var, (byte) 12);
        u47Var.setLayoutManager(qvVar);
        u47Var.i(new ah3((byte) 8));
        t47Var.addView(u47Var, f2i.c(-1.0f, -1));
        if (j20Var != null && j20Var.g) {
            ik3 ik3Var = new ik3(j08Var, (byte) 28);
            zu4 zu4Var2 = new zu4((Object) j08Var, (byte) 18);
            j20Var.b = ik3Var;
            j20Var.c = zu4Var2;
            TextureView textureView = (TextureView) j20Var.a;
            if (textureView != null) {
                ik3Var.a(textureView);
            }
            if (j20Var.d && (zu4Var = (zu4) j20Var.c) != null) {
                zu4Var.a(Integer.valueOf(j20Var.e), Integer.valueOf(j20Var.f));
            }
        }
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public nb2 getCell() {
        u47 u47Var = this.w0;
        if (u47Var == null) {
            return null;
        }
        for (int i = 0; i < u47Var.getChildCount(); i++) {
            if (u47Var.getChildAt(i) instanceof nb2) {
                return (nb2) u47Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // y34
    public final x34 a() {
        return new y47(this, getContext());
    }

    @Override // y34
    public float getBounceScale() {
        return 0.02f;
    }

    @Override // y34
    public z69 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new z69();
        }
        float scaleX = viewGroup.getScaleX();
        return new z69(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - pm.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - pm.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + pm.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + pm.M(71.0f));
    }

    @Override // y34
    public final void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
        if (this.A0) {
            s();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        if (((n57) r0.get(0)).U == s92.b) goto L11;
     */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        boolean z;
        t47 t47Var = this.v0;
        t47Var.measure(i, i2);
        setMeasuredDimension(t47Var.getMeasuredWidth(), t47Var.getMeasuredHeight());
        k();
        if (this.F0) {
            ArrayList arrayList = this.x0;
            if (arrayList != null) {
                z = true;
                if (arrayList.size() == 1) {
                }
            }
            z = false;
            float min = Math.min((View.MeasureSpec.getSize(i) - pm.M(z ? 0.0f : 44.0f)) / getMeasuredWidth(), (View.MeasureSpec.getSize(i2) - pm.M(z ? 0.0f : 192.0f)) / getMeasuredHeight());
            if (min < 1.0f) {
                setScale(min);
            }
            PointF position = getPosition();
            if (!z) {
                position.x -= Math.min(1.0f, min) * pm.M(19.0f);
            }
            setPosition(position);
            this.F0 = false;
        }
    }

    public final float r(RectF rectF) {
        dta dtaVar;
        float y;
        float f;
        float f2;
        float f3;
        float f4 = 2.1474836E9f;
        float f5 = -2.1474836E9f;
        int i = 0;
        float f6 = 2.1474836E9f;
        float f7 = -2.1474836E9f;
        while (true) {
            u47 u47Var = this.w0;
            if (i >= u47Var.getChildCount()) {
                rectF.set(f4, f6, f7, f5);
                return pm.M(yda.U0);
            }
            View childAt = u47Var.getChildAt(i);
            boolean z = childAt instanceof nb2;
            t47 t47Var = this.v0;
            if (z) {
                nb2 nb2Var = (nb2) childAt;
                if (nb2Var.getMessageObject() == null || !nb2Var.getMessageObject().u4() || nb2Var.getPhotoImage() == null) {
                    float x = childAt.getX() + t47Var.getX() + nb2Var.getBackgroundDrawableLeft() + pm.M(1.0f);
                    if (this.y0 == null) {
                        x += pm.M(8.0f);
                    }
                    float x2 = ((childAt.getX() + t47Var.getX()) + nb2Var.getBackgroundDrawableRight()) - pm.M(1.66f);
                    float M = pm.M(2.0f) + childAt.getY() + t47Var.getY() + nb2Var.getBackgroundDrawableTop();
                    y = ((childAt.getY() + t47Var.getY()) + nb2Var.getBackgroundDrawableBottom()) - pm.M(1.0f);
                    f = x;
                    f2 = x2;
                    f3 = M;
                } else {
                    f = nb2Var.getX() + t47Var.getX() + nb2Var.getPhotoImage().O0;
                    f2 = nb2Var.getPhotoImage().v() + nb2Var.getX() + t47Var.getX();
                    f3 = nb2Var.getY() + t47Var.getY() + nb2Var.getPhotoImage().P0;
                    y = nb2Var.getPhotoImage().w() + nb2Var.getY() + t47Var.getY();
                }
                f4 = Math.min(Math.min(f4, f), f2);
                f7 = Math.max(Math.max(f7, f), f2);
                f6 = Math.min(Math.min(f6, f3), y);
                f5 = Math.max(Math.max(f5, f3), y);
            } else if (childAt instanceof pl1) {
                pl1 pl1Var = (pl1) childAt;
                if (pl1Var instanceof me2) {
                    me2 me2Var = (me2) pl1Var;
                    if (me2Var.B0 != null && (dtaVar = me2Var.H0) != null && dtaVar.Q != null) {
                        float x3 = pl1Var.getX() + t47Var.getX() + pl1Var.getBoundsLeft();
                        float x4 = pl1Var.getX() + t47Var.getX() + pl1Var.getBoundsRight();
                        float y2 = pl1Var.getY() + t47Var.getY();
                        float y3 = pl1Var.getY() + t47Var.getY() + pl1Var.getMeasuredHeight();
                        f4 = Math.min(Math.min(f4, x3), x4);
                        f7 = Math.max(Math.max(f7, x3), x4);
                        f6 = Math.min(Math.min(f6, y2), y3);
                        f5 = Math.max(Math.max(f5, y2), y3);
                    }
                }
            }
            i++;
        }
    }

    public final void s() {
        u47 u47Var = this.w0;
        u47Var.invalidate();
        for (int i = 0; i < u47Var.getChildCount(); i++) {
            u47Var.getChildAt(i).invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa A[LOOP:1: B:36:0x00a4->B:38:0x00aa, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setupTheme(s5b s5bVar) {
        SparseIntArray T0;
        int[] iArr;
        int i;
        cve i2;
        if (s5bVar == null) {
            this.H0.clear();
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (eve.Q0(string) == null || eve.Q0(string).o()) {
            string = "Blue";
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (eve.Q0(string2) == null || !eve.Q0(string2).o()) {
            string2 = "Dark Blue";
        }
        dve dveVar = eve.I;
        if (!string.equals(string2)) {
            str2 = string2;
        } else if (dveVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
            str2 = string2;
            boolean z = s5bVar.y0;
            this.G0 = z;
            dve Q0 = !z ? eve.Q0(str2) : eve.Q0(str);
            String[] strArr = new String[1];
            String str3 = Q0.d;
            T0 = str3 == null ? eve.T0(null, str3, strArr) : eve.T0(new File(Q0.b), null, strArr);
            this.H0.clear();
            iArr = eve.Zl;
            if (iArr != null) {
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    this.H0.put(i3, iArr[i3]);
                }
            }
            for (i = 0; i < T0.size(); i++) {
                this.H0.put(T0.keyAt(i), T0.valueAt(i));
            }
            i2 = Q0.i(false);
            if (i2 != null) {
                i2.d(T0, this.H0);
            }
            s();
        }
        str = string;
        boolean z2 = s5bVar.y0;
        this.G0 = z2;
        if (!z2) {
        }
        String[] strArr2 = new String[1];
        String str32 = Q0.d;
        if (str32 == null) {
        }
        this.H0.clear();
        iArr = eve.Zl;
        if (iArr != null) {
        }
        while (i < T0.size()) {
        }
        i2 = Q0.i(false);
        if (i2 != null) {
        }
        s();
    }
}
