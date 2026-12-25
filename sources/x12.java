// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class x12 extends r04 {
    public be1 i2;
    public final /* synthetic */ ChatActivityEnterView j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x12(ChatActivityEnterView chatActivityEnterView, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.j2 = chatActivityEnterView;
    }

    @Override // r04
    public final void F() {
        y12 y12Var = this.j2.R3;
        if (y12Var != null) {
            y12Var.k1();
        }
    }

    @Override // r04
    public final void G() {
        y12 y12Var = this.j2.R3;
        if (y12Var != null) {
            y12Var.c();
        }
    }

    public final void K(Uri uri, String str) {
        wx1 wx1Var = this.j2.H3;
        Utilities.e.b(new hr1(this, uri, cn.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), wx1Var != null && wx1Var.B()), (byte) 9));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        wx1 wx1Var = chatActivityEnterView.H3;
        if (wx1Var == null || wx1Var.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        l17 l17Var = (l17) arrayList.get(0);
        if (chatActivityEnterView.r3) {
            cn.x1(this);
            cn.h3(new v12(this, arrayList, file, b), 100L);
        } else {
            PhotoViewer.r0().U1(null, wx1Var, chatActivityEnterView.N4);
            PhotoViewer.r0().p1(arrayList, 0, 2, false, new w12(this, l17Var, file), chatActivityEnterView.H3);
        }
    }

    public final void M(mo4 mo4Var, boolean z, int i, int i2) {
        qh7 threadMessage;
        qh7 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        wx1 wx1Var = chatActivityEnterView.H3;
        qj7 qj7Var = chatActivityEnterView.P0;
        if (qj7Var != null) {
            qj7Var.f(true);
            chatActivityEnterView.P0 = null;
        }
        lx1 lx1Var = chatActivityEnterView.N3;
        if (lx1Var != null && wx1Var != null && lx1Var.f) {
            wx1Var.Gc();
            return;
        }
        s26 s26Var = (s26) mo4Var.b;
        boolean hasMimeType = s26Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.V;
        if (hasMimeType) {
            Uri b = s26Var.b();
            long j = chatActivityEnterView.I3;
            qh7 qh7Var = chatActivityEnterView.L3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            epa.S(k5Var, null, null, b, null, "image/gif", j, qh7Var, threadMessage2, null, chatActivityEnterView.N3, z, mo4Var, wx1Var != null ? wx1Var.e7() : null);
        } else {
            Uri b2 = s26Var.b();
            long j2 = chatActivityEnterView.I3;
            qh7 qh7Var2 = chatActivityEnterView.L3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            epa.X(k5Var, b2, j2, qh7Var2, threadMessage, mo4Var, null, z, 0, wx1Var != null ? wx1Var.e7() : null);
        }
        y12 y12Var = chatActivityEnterView.R3;
        if (y12Var != null) {
            y12Var.p(null, true, i, i2, 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        boolean z = false;
        if (this.j2.e0) {
            return false;
        }
        if (keyEvent.getAction() == 0 && keyEvent.isCtrlPressed() && !keyEvent.isAltPressed()) {
            int i2 = 4;
            if (keyEvent.isShiftPressed()) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 41) {
                    if (keyCode != 44) {
                        if (keyCode == 47 || keyCode == 52) {
                            i = 8;
                        }
                        i = 0;
                    } else {
                        i = 256;
                    }
                    if (!z) {
                    }
                    if (z) {
                    }
                }
                i = 4;
                if (!z) {
                }
                if (z) {
                }
            } else {
                int keyCode2 = keyEvent.getKeyCode();
                if (keyCode2 != 30) {
                    if (keyCode2 != 33) {
                        if (keyCode2 == 37) {
                            i = 2;
                        } else if (keyCode2 != 39) {
                            if (keyCode2 == 49) {
                                i = 16;
                            }
                            i = 0;
                        } else {
                            i = 0;
                            z = true;
                        }
                    }
                    i = 4;
                } else {
                    i = 1;
                }
                if ((!z || i != 0) && getSelectionStart() != getSelectionEnd()) {
                    if (z) {
                        E(null);
                        return true;
                    }
                    if (getText() != null) {
                        int selectionStart = getSelectionStart();
                        int selectionEnd = getSelectionEnd();
                        if (selectionStart >= 0 && selectionEnd >= 0) {
                            if (selectionStart > selectionEnd) {
                                selectionEnd = selectionStart;
                                selectionStart = selectionEnd;
                            }
                            if (selectionStart < selectionEnd) {
                                if ((c(selectionStart, selectionEnd) & i) == 0) {
                                    if (i == 4) {
                                        i2 = 49435;
                                    } else if (i == 16384) {
                                        i2 = 32772;
                                    } else if (i == 32768) {
                                        i2 = 16388;
                                    }
                                    b(i2, selectionStart, selectionEnd);
                                    a(i, selectionStart, selectionEnd);
                                    return true;
                                }
                                b(i, selectionStart, selectionEnd);
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final z6c getResourcesProvider() {
        return this.j2.N4;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        wx1 wx1Var = chatActivityEnterView.H3;
        if (wx1Var != null) {
            wx1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.H0(menu);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection == null) {
            return null;
        }
        try {
            float f = ChatActivityEnterView.s9;
            if ((chatActivityEnterView.T2 != null) || chatActivityEnterView.o9) {
                t14.b(editorInfo, null);
            } else {
                t14.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            }
            return wcf.a(onCreateInputConnection, editorInfo, new ye1((Object) this, (byte) 15));
        } catch (Throwable th) {
            rk4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override // r04, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        chatActivityEnterView.W = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.W) {
            int lineCount = getLineCount();
            chatActivityEnterView.a0 = lineCount;
            chatActivityEnterView.j2(lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim()));
            chatActivityEnterView.q2(chatActivityEnterView.a0 > 2 && !TextUtils.isEmpty(getText().toString().trim()));
        }
        chatActivityEnterView.W = false;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        y12 y12Var = this.j2.R3;
        if (y12Var != null) {
            y12Var.C();
        }
    }

    @Override // v04, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        d76 d76Var;
        u02 u02Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.j2;
        y12 y12Var = chatActivityEnterView.R3;
        if (y12Var != null) {
            y12Var.n();
        }
        tz1 tz1Var = chatActivityEnterView.U0;
        if (tz1Var != null) {
            boolean z = (chatActivityEnterView.H3 == null || (u02Var = chatActivityEnterView.I0) == null || u02Var.getSelectionEnd() == chatActivityEnterView.I0.getSelectionStart()) ? false : true;
            if (tz1Var.x != z) {
                tz1Var.x = z;
                tz1Var.invalidate();
            }
            if (z || (d76Var = chatActivityEnterView.Q8) == null) {
                return;
            }
            d76Var.v();
            chatActivityEnterView.Q8 = null;
        }
    }

    @Override // r04, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ChatActivityEnterView chatActivityEnterView = this.j2;
            chatActivityEnterView.P2 = true;
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("image/*") && chatActivityEnterView.T2 == null) {
                K(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        final byte b = 0;
        if (!chatActivityEnterView.w4 && chatActivityEnterView.t4 == null) {
            if (!chatActivityEnterView.D0 && !chatActivityEnterView.Y0()) {
                be1 be1Var = this.i2;
                if (be1Var == null) {
                    be1Var = new be1(this);
                    this.i2 = be1Var;
                    be1Var.h = new Runnable(this) { // from class: u12
                        public final /* synthetic */ x12 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            x12 x12Var = this.b;
                            switch (b2) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = x12Var.j2;
                                    float f = ChatActivityEnterView.s9;
                                    chatActivityEnterView2.p2();
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = x12Var.j2;
                                    chatActivityEnterView3.d4 = false;
                                    chatActivityEnterView3.v1();
                                    break;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                be1Var.i = false;
                be1Var.c = 0;
                be1Var.a(rectF);
                return this.i2.b(motionEvent);
            }
            final byte b2 = 1;
            if (chatActivityEnterView.Z0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    requestFocus();
                }
                chatActivityEnterView.o2(cn.D ? 0 : 2, 0, true, true);
                if (!chatActivityEnterView.r4) {
                    chatActivityEnterView.v1();
                    return true;
                }
                chatActivityEnterView.g2(false, true, false, true);
                chatActivityEnterView.d4 = true;
                cn.h3(new Runnable(this) { // from class: u12
                    public final /* synthetic */ x12 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        x12 x12Var = this.b;
                        switch (b22) {
                            case 0:
                                ChatActivityEnterView chatActivityEnterView2 = x12Var.j2;
                                float f = ChatActivityEnterView.s9;
                                chatActivityEnterView2.p2();
                                break;
                            default:
                                ChatActivityEnterView chatActivityEnterView3 = x12Var.j2;
                                chatActivityEnterView3.d4 = false;
                                chatActivityEnterView3.v1();
                                break;
                        }
                    }
                }, 200L);
                return true;
            }
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (chatActivityEnterView.D0 || chatActivityEnterView.Y0()) {
            return super.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = cn.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override // v04
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        j5b j5bVar = this.j2.e2;
        if (j5bVar.getForeground() != null) {
            j5bVar.invalidateDrawable(j5bVar.getForeground());
        }
    }
}
