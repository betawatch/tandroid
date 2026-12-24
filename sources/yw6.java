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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yw6 extends FrameLayout implements e8c {
    public TLRPC.FileLocation H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public final byte N;
    public int O;
    public xw6 P;
    public final int Q;
    public final hqb R;
    public boolean S;
    public final ww6 a;
    public final p5b b;
    public final p5b c;
    public final h8c d;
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
    public yw6(int i, int i2, h8c h8cVar, Context context, boolean z) {
        super(context);
        this.O = -1;
        this.Q = hwc.w0;
        this.R = new hqb(null, false);
        this.d = h8cVar;
        this.L = l8c.u0(l8c.s6, h8cVar);
        this.M = l8c.u0(l8c.h6, h8cVar);
        this.N = i2;
        this.e = new le0((h8c) null);
        ww6 ww6Var = new ww6(this, context, h8cVar);
        this.a = ww6Var;
        ww6Var.setRoundRadius(cn.M(23.0f));
        boolean z2 = xo6.a0;
        addView(ww6Var, mgf.d(46, 46.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : i + 7, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        p5b p5bVar = new p5b(context);
        this.b = p5bVar;
        n9c.W(p5bVar, l8c.A6, h8cVar);
        p5bVar.setTextSize(17);
        p5bVar.setTypeface(cn.o());
        p5bVar.setGravity((xo6.a0 ? 5 : 3) | 48);
        boolean z3 = xo6.a0;
        addView(p5bVar, mgf.d(-1, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 46.0f : i2 + 68, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        j38.i(p5bVar);
        p5b p5bVar2 = new p5b(context);
        this.c = p5bVar2;
        p5bVar2.setTextSize(14);
        p5bVar2.setGravity((xo6.a0 ? 5 : 3) | 48);
        boolean z4 = xo6.a0;
        addView(p5bVar2, mgf.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 28.0f : i2 + 68, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i3 = l8c.Ei;
            l4a d0 = l8c.d0(l8c.u0(i3, h8cVar), 1, -1);
            j9c M = n9c.M(i3);
            imageView.setBackground(d0);
            n9c.j(imageView, d0, null, M, h8cVar);
            imageView.setImageResource(R.drawable.ic_ab_other);
            n9c.s(imageView, l8c.Di, h8cVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, mgf.e(60, 64, (xo6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new e95(this, (byte) 29));
            imageView.setContentDescription(xo6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (this.S) {
            return;
        }
        int i = l8c.s6;
        h8c h8cVar = this.d;
        int u0 = l8c.u0(i, h8cVar);
        int u02 = l8c.u0(l8c.h6, h8cVar);
        if (u0 == this.L && u02 == this.M) {
            return;
        }
        p5b p5bVar = this.c;
        if (p5bVar != null) {
            int textColor = p5bVar.getTextColor();
            if (textColor == this.L) {
                p5bVar.setTextColor(u0);
            } else if (textColor == this.M) {
                p5bVar.setTextColor(u02);
            }
        }
        this.L = u0;
        this.M = u02;
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        float f;
        float f2;
        p5b p5bVar = this.c;
        p5b p5bVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            p5bVar2.l("", false);
            p5bVar.l("", false);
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
            boolean z2 = xo6.a0;
            p5bVar2.setLayoutParams(mgf.d(-1, 20.0f, (z2 ? 5 : 3) | 48, z2 ? c ? 46 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, xo6.a0 ? b + 68 : c ? 46 : 28, 0.0f));
            boolean z3 = xo6.a0;
            int i = (z3 ? 5 : 3) | 48;
            float f3 = z3 ? c ? 46 : 28 : b + 68;
            if (z3) {
                f2 = b + 68;
            } else {
                f2 = c ? 46 : 28;
            }
            p5bVar.setLayoutParams(mgf.d(-1, 20.0f, i, f3, 34.5f, f2, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                boolean z4 = imageView2.getVisibility() == 0;
                boolean z5 = xo6.a0;
                p5bVar2.setLayoutParams(mgf.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? z4 ? 54 : 28 : b + 68, (charSequence2 == null || charSequence2.length() > 0) ? 11.5f : 20.5f, xo6.a0 ? b + 68 : z4 ? 54 : 28, 0.0f));
                boolean z6 = xo6.a0;
                int i2 = (z6 ? 5 : 3) | 48;
                float f4 = z6 ? z4 ? 54 : 28 : b + 68;
                if (z6) {
                    f = b + 68;
                } else {
                    f = z4 ? 54 : 28;
                }
                p5bVar.setLayoutParams(mgf.d(-1, 20.0f, i2, f4, 34.5f, f, 0.0f));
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
            ww6 ww6Var = this.a;
            p5b p5bVar = this.b;
            le0 le0Var = this.e;
            boolean z2 = true;
            p5b p5bVar2 = this.c;
            if (!z) {
                if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    TLRPC.ChatPhoto chatPhoto = chat.photo;
                    TLRPC.FileLocation fileLocation3 = chatPhoto != null ? chatPhoto.photo_small : null;
                    if (i != 0) {
                        int i2 = pq7.A5;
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
                        p5bVar.l(charSequence, false);
                    } else {
                        if (str == null) {
                            str = chat.title;
                        }
                        this.x = str;
                        p5bVar.l(str, false);
                    }
                    CharSequence charSequence2 = this.w;
                    int i3 = this.L;
                    if (charSequence2 != null) {
                        p5bVar2.setTextColor(i3);
                        p5bVar2.l(this.w, false);
                    } else {
                        p5bVar2.setTextColor(i3);
                        if (chat.participants_count != 0) {
                            if (!hh2.T(chat) || chat.megagroup) {
                                p5bVar2.l(xo6.G(chat.participants_count, "Members", new Object[0]), false);
                            } else {
                                p5bVar2.l(xo6.G(chat.participants_count, "Subscribers", new Object[0]), false);
                            }
                        } else if (chat.has_geo) {
                            p5bVar2.l(xo6.M0(2131748278, null), false);
                        } else if (hh2.t0(chat)) {
                            p5bVar2.l(xo6.M0(2131748274, null), false);
                        } else {
                            p5bVar2.l(xo6.M0(2131748277, null), false);
                        }
                    }
                    this.H = fileLocation3;
                    ww6Var.g(chat, le0Var);
                    return;
                }
                return;
            }
            TLRPC.User user = (TLRPC.User) tLObject;
            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
            TLRPC.FileLocation fileLocation4 = userProfilePhoto != null ? userProfilePhoto.photo_small : null;
            if (i != 0) {
                int i4 = pq7.A5;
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
                    str2 = uwc.r(user);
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
                p5bVar.l(charSequence3, false);
            } else {
                if (str2 == null) {
                    str2 = uwc.r(user);
                }
                this.x = str2;
                p5bVar.l(y50.f(p5bVar, str2, false, null, 0), false);
            }
            if (this.w != null) {
                p5bVar2.setTextColor(this.L);
                p5bVar2.l(this.w, false);
            } else {
                String q = km3.q(user);
                if (user.bot) {
                    p5bVar2.setTextColor(this.L);
                    if (this.K && !TextUtils.isEmpty(q)) {
                        p5bVar2.l(q, false);
                    } else if (user.bot_chat_history || this.I) {
                        p5bVar2.l(xo6.M0(2131752889, null), false);
                    } else {
                        p5bVar2.l(xo6.M0(2131752890, null), false);
                    }
                } else if (!this.K || TextUtils.isEmpty(q)) {
                    long j = user.id;
                    int i5 = this.Q;
                    if (j == hwc.h(i5).e() || (((userStatus = user.status) != null && userStatus.expires > ConnectionsManager.getInstance(i5).getCurrentTime()) || pq7.v1(i5).f0.containsKey(Long.valueOf(user.id)))) {
                        p5bVar2.setTextColor(this.M);
                        p5bVar2.l(xo6.M0(2131747388, null), false);
                    } else {
                        p5bVar2.setTextColor(this.L);
                        p5bVar2.l(xo6.d0(i5, user, null, null), false);
                    }
                } else {
                    p5bVar2.l(q, false);
                    p5bVar2.setTextColor(this.L);
                }
            }
            this.H = fileLocation4;
            ww6Var.g(user, le0Var);
        }
    }

    public yg0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public hqb getStoryAvatarParams() {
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
                l8c.i0.setColor(l8c.u0(i, this.d));
            }
            canvas.drawLine(xo6.a0 ? 0.0f : cn.M(68.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(68.0f) : 0), getMeasuredHeight() - 1, this.O >= 0 ? l8c.i0 : l8c.h0);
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
        n9c.s(this.h, l8c.Vg, this.d, PorterDuff.Mode.MULTIPLY);
        addView(this.h, mgf.e(52, 64, (xo6.a0 ? 3 : 5) | 48));
    }

    public void setDelegate(xw6 xw6Var) {
        this.P = xw6Var;
    }

    public void setDividerColor(int i) {
        this.O = i;
    }

    public void setIsAdmin(boolean z) {
        this.I = z;
    }

    public void setNameColor(int i) {
        p5b p5bVar = this.b;
        n9c.q(p5bVar);
        p5bVar.setTextColor(i);
    }

    @Override // e8c
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
