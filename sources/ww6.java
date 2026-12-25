// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ww6 extends FrameLayout implements w6c {
    public TLRPC.FileLocation H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public final byte N;
    public int O;
    public vw6 P;
    public final int Q;
    public final ipb R;
    public boolean S;
    public final uw6 a;
    public final q4b b;
    public final q4b c;
    public final z6c d;
    public final le0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public ww6(int i, int i2, z6c z6cVar, Context context, boolean z) {
        super(context);
        this.O = -1;
        this.Q = yuc.w0;
        byte b = 0;
        this.R = new ipb(null, false);
        this.d = z6cVar;
        this.L = d7c.u0(d7c.s6, z6cVar);
        this.M = d7c.u0(d7c.h6, z6cVar);
        this.N = i2;
        this.e = new le0((z6c) null);
        uw6 uw6Var = new uw6(this, context, z6cVar);
        this.a = uw6Var;
        uw6Var.setRoundRadius(cn.M(23.0f));
        boolean z2 = uo6.a0;
        addView(uw6Var, eff.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        this.b = q4bVar;
        f8c.W(q4bVar, d7c.A6, z6cVar);
        q4bVar.setTextSize(17);
        q4bVar.setTypeface(cn.o());
        q4bVar.setGravity((uo6.a0 ? 5 : 3) | 48);
        boolean z3 = uo6.a0;
        addView(q4bVar, eff.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        v28.i(q4bVar);
        q4b q4bVar2 = new q4b(context);
        this.c = q4bVar2;
        q4bVar2.setTextSize(14);
        q4bVar2.setGravity((uo6.a0 ? 5 : 3) | 48);
        boolean z4 = uo6.a0;
        addView(q4bVar2, eff.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = d7c.Ei;
            k3a d0 = d7c.d0(d7c.u0(i3, z6cVar), 1, -1);
            b8c M = f8c.M(i3);
            imageView.setBackground(d0);
            f8c.j(imageView, d0, null, M, z6cVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            f8c.s(imageView, d7c.Di, z6cVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, eff.e(60, 64, (uo6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new tw6(this, b));
            imageView.setContentDescription(uo6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.S) {
            return;
        }
        int i = d7c.s6;
        z6c z6cVar = this.d;
        int u0 = d7c.u0(i, z6cVar);
        int u02 = d7c.u0(d7c.h6, z6cVar);
        if (u0 == this.L && u02 == this.M) {
            return;
        }
        q4b q4bVar = this.c;
        if (q4bVar != null) {
            int textColor = q4bVar.getTextColor();
            if (textColor == this.L) {
                q4bVar.setTextColor(u0);
            } else if (textColor == this.M) {
                q4bVar.setTextColor(u02);
            }
        }
        this.L = u0;
        this.M = u02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        q4b q4bVar = this.c;
        q4b q4bVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            q4bVar2.l("", false);
            q4bVar.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.w = charSequence2;
        this.s = charSequence;
        this.n = tLObject;
        ImageView imageView = this.f;
        byte b = this.N;
        if (imageView != null) {
            boolean c = this.P.c(this, false);
            imageView.setVisibility(c ? 0 : 4);
            boolean z2 = uo6.a0;
            q4bVar2.setLayoutParams(eff.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? c ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, uo6.a0 ? b + 68 : c ? 46 : 28, 0.0f));
            boolean z3 = uo6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? c ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = c ? 46 : 28;
            }
            q4bVar.setLayoutParams(eff.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = uo6.a0;
                q4bVar2.setLayoutParams(eff.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, uo6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = uo6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                q4bVar.setLayoutParams(eff.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
            }
        }
        this.J = z;
        setWillNotDraw(true ^ z);
        d(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x018f, code lost:
    
        if (r15.equals(r10) != false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0069, code lost:
    
        if (r15.equals(r14.x) != false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i) {
        String str;
        TLRPC.FileLocation fileLocation;
        String str2;
        TLRPC.UserStatus userStatus;
        TLRPC.FileLocation fileLocation2;
        TLObject tLObject = this.n;
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.User;
            uw6 uw6Var = this.a;
            q4b q4bVar = this.b;
            le0 le0Var = this.e;
            boolean z2 = true;
            q4b q4bVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = cq7.A5;
                        boolean z3 = (i & 2) != 0 && ((fileLocation = this.H) == null ? fileLocation3 != null : !(fileLocation3 != null && fileLocation.volume_id == fileLocation3.volume_id && fileLocation.local_id == fileLocation3.local_id));
                        if (z3 || this.s != null || (r10 = this.x) == null || (i & 1) == 0) {
                            str = null;
                        } else {
                            str = chat.title;
                        }
                        z2 = z3;
                        if (!z2) {
                            return;
                        }
                    } else {
                        str = null;
                    }
                    le0Var.p(chat);
                    CharSequence charSequence = this.s;
                    if (charSequence != null) {
                        this.x = null;
                        q4bVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        q4bVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.L;
                    if (charSequence2 != null) {
                        q4bVar2.setTextColor(i3);
                        q4bVar2.l(this.w, false);
                    } else {
                        q4bVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!fh2.T(chat) || chat.megagroup) {
                                q4bVar2.l(uo6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                q4bVar2.l(uo6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            q4bVar2.l(uo6.M0(2131748281, null), false);
                        } else if (fh2.t0(chat)) {
                            q4bVar2.l(uo6.M0(2131748277, null), false);
                        } else {
                            q4bVar2.l(uo6.M0(2131748280, null), false);
                        }
                    }
                    this.H = fileLocation3;
                    uw6Var.g(chat, le0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = cq7.A5;
                boolean z4 = (i & 2) != 0 && ((fileLocation2 = this.H) == null ? fileLocation4 != null : !(fileLocation4 != null && fileLocation2.volume_id == fileLocation4.volume_id && fileLocation2.local_id == fileLocation4.local_id));
                if (!z4 && (i & 4) != 0) {
                    TLRPC.UserStatus userStatus2 = user.status;
                    if ((userStatus2 != null ? userStatus2.expires : 0) != this.y) {
                        z4 = true;
                    }
                }
                if (z4 || this.s != null || this.x == null || (i & 1) == 0) {
                    str2 = null;
                } else {
                    str2 = lvc.r(user);
                }
                z2 = z4;
                if (!z2) {
                    return;
                }
            } else {
                str2 = null;
            }
            le0Var.q(user);
            TLRPC.UserStatus userStatus3 = user.status;
            if (userStatus3 != null) {
                this.y = userStatus3.expires;
            } else {
                this.y = 0;
            }
            CharSequence charSequence3 = this.s;
            if (charSequence3 != null) {
                this.x = null;
                q4bVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = lvc.r(user);
                }
                this.x = str2;
                q4bVar.l(y50.f(q4bVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                q4bVar2.setTextColor(this.L);
                q4bVar2.l(this.w, false);
            } else {
                String q = im3.q(user);
                if (user.bot) {
                    q4bVar2.setTextColor(this.L);
                    if (this.K && !TextUtils.isEmpty(q)) {
                        q4bVar2.l(q, false);
                    } else if (user.bot_chat_history || this.I) {
                        q4bVar2.l(uo6.M0(2131752889, null), false);
                    } else {
                        q4bVar2.l(uo6.M0(2131752890, null), false);
                    }
                } else if (!this.K || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.Q;
                    if (j == yuc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || cq7.w1(i5).f0.containsKey(Long.valueOf(user.id)))) {
                        q4bVar2.setTextColor(this.M);
                        q4bVar2.l(uo6.M0(2131747391, null), false);
                    } else {
                        q4bVar2.setTextColor(this.L);
                        q4bVar2.l(uo6.d0(i5, user, null, null), false);
                    }
                } else {
                    q4bVar2.l(q, false);
                    q4bVar2.setTextColor(this.L);
                }
            }
            this.H = fileLocation4;
            uw6Var.g(user, le0Var);
        }
    }

    public yg0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public ipb getStoryAvatarParams() {
        return this.R;
    }

    public TL_stories.StoryItem getStoryItem() {
        return this.r;
    }

    public long getUserId() {
        TLObject tLObject = this.n;
        if (tLObject instanceof TLRPC.User) {
            return ((TLRPC.User) tLObject).id;
        }
        return 0L;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.J) {
            int i = this.O;
            if (i >= 0) {
                d7c.i0.setColor(d7c.u0(i, this.d));
            }
            canvas.drawLine(uo6.a0 ? 0.0f : cn.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(68.0f) : 0), getMeasuredHeight() - 1, this.O >= 0 ? d7c.i0 : d7c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(64.0f) + (this.J ? 1 : 0), TLObject.FLAG_30));
    }

    public void setCustomImageVisible(boolean z) {
        ImageView imageView = this.h;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(z ? 0 : 8);
    }

    public void setCustomRightImage(int i) {
        ImageView imageView = new ImageView(getContext());
        this.h = imageView;
        imageView.setImageResource(i);
        this.h.setScaleType(ImageView.ScaleType.CENTER);
        f8c.s(this.h, d7c.Vg, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, eff.e(52, 64, (uo6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(vw6 vw6Var) {
        this.P = vw6Var;
    }

    public void setDividerColor(int i) {
        this.O = i;
    }

    public void setIsAdmin(boolean z) {
        this.I = z;
    }

    public void setNameColor(int i) {
        q4b q4bVar = this.b;
        f8c.q(q4bVar);
        q4bVar.setTextColor(i);
    }

    @Override // w6c
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
